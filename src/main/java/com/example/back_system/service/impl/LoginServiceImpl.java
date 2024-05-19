package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.*;
import com.example.back_system.entity.*;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.LoginUser;
import com.example.back_system.pojo.LoginUserDTO;
import com.example.back_system.service.LoginService;
import com.example.back_system.utils.*;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

@Service
public class LoginServiceImpl implements LoginService {

    @Resource
    private AuthenticationManager authenticationManager;
    @Resource
    private UserRoleDao userRoleDao;
    @Resource
    private UserDao userDao;
    @Resource
    private RedisCache redisCache;
    @Resource
    private ModelMapper modelMapper;
    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;
    @Resource
    private PasswordEncoder passwordEncoder;

    @Value("${token.expired:7}")
    private Integer expireTime;

    private static final Pattern COMPILE = Pattern.compile("^1[3-9]\\d{9}$");

    @Override
    public ApiResponse<?> register(LoginUserDTO register) {
        if (!ObjectUtils.isEmpty(register.getTel())) {
            Boolean format = format(register.getTel());
            if (!format) {
                return new ApiResponse<>(300, "电话号码格式错误");
            }
            // 转为数据库封装类
            UserEntity user = modelMapper.map(register, UserEntity.class);
            // 生成用户id
            String id = snowflakeIdGenerator.generateId();
            user.setUserId(id);
            user.setNickname(RandomNickname.generateRandomNickname(6));
            user.setAvatar("default.jpg");
            //密码加密后存储
            String encode = passwordEncoder.encode(user.getPassword());
            user.setPassword(encode);
            user.setCreateBy(id);

            int insert;
            try {
                insert = userDao.insert(user);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(301, "电话号码已被注册，换个试试？");
            }
            // 添加角色权限信息
            UserRoleEntity userRole = new UserRoleEntity();
            userRole.setUserId(user.getUserId());
            // 赋予未认证用户角色及其权限
            userRole.setRoleId("1");
            int insert1 = userRoleDao.insert(userRole);
            if (insert1 <= 0) {
                return new ApiResponse<>(300, "赋权失败，请联系管理员");
            }
            if (insert > 0) {
                return new ApiResponse<>(200, "注册成功");
            }
        }
        return new ApiResponse<>(300, "电话号码为空");
    }

    @Override
    public ApiResponse<?> login(LoginUserDTO user) {
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(user.getTel(), user.getPassword());
        try {
            Authentication authenticate = authenticationManager.authenticate(authenticationToken);
            LoginUser loginUser = (LoginUser) authenticate.getPrincipal();
            String userId = loginUser.getUser().getUserId();
            // 创建token
            String token = JwtUtil.createJwt(userId);
            // 将登录的用户数据存入redis并设置过期时间
            redisCache.setCacheObject(userId, loginUser, expireTime, TimeUnit.DAYS);

            HashMap<String, String> map = new HashMap<>();
            map.put("token", token);
            map.put("role", userRoleDao.selectById(userId).getRoleId());
            map.put("avatar", ImageUtil.imagePathAccessible(loginUser.getUser().getAvatar(), "user"));
            map.put("nickname", loginUser.getUser().getNickname());
            map.put("userId", loginUser.getUser().getUserId());
            map.put("tel", loginUser.getUser().getTel());
            map.put("status", loginUser.getUser().getStatus());
            map.put("userType", loginUser.getUser().getUserType());
            return new ApiResponse<>(200, "登陆成功", map);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "账号或密码错误");
        }
    }

    @Override
    public ApiResponse<?> logout() {

        String userId = UserInformationUtil.userInformation().getUser().getUserId();

        if (redisCache.deleteObject(userId)) {
            return new ApiResponse<>(200, "退出成功");
        } else {
            return new ApiResponse<>(300, "服务器异常，请稍后再试");
        }
    }

    @Resource
    private ResumeDao resumeDao;
    @Resource
    private PositionDao positionDao;
    @Resource
    private ResumeFavoritesDao resumeFavoritesDao;
    @Resource
    private PositionFavoritesDao positionFavoritesDao;
    @Resource
    private EmployerFavoritesDao employerFavoritesDao;
    @Resource
    private EmployerInfoDao employerInfoDao;
    @Resource
    private StudentInfoDao studentInfoDao;
    @Override
    public ApiResponse<?> destroyAccount(String password) {
        String userId = UserInformationUtil.userInformation().getUser().getUserId();
        UserEntity user = userDao.selectById(userId);
        if (passwordEncoder.matches(password, user.getPassword())) {
            try {
                // 删除user_role表中对应的信息
                userRoleDao.delete(new QueryWrapper<UserRoleEntity>().eq("user_id",userId));
                // 删除收藏简历信息
                resumeFavoritesDao.delete(new QueryWrapper<ResumeFavoritesEntity>().eq("user_id",userId));
                // 删除收藏兼职岗位信息
                positionFavoritesDao.delete(new QueryWrapper<PositionFavoritesEntity>().eq("user_id",userId));
                // 删除简历信息
                resumeDao.delete(new QueryWrapper<ResumeEntity>().eq("user_id",userId));
                // 删除兼职岗位信息
                positionDao.delete(new QueryWrapper<PositionEntity>().eq("user_id",userId));
                // 删除收藏雇主信息
                employerFavoritesDao.delete(new QueryWrapper<EmployerFavoritesEntity>().eq("user_id",userId));
                // 删除雇主信息
                employerInfoDao.delete(new QueryWrapper<EmployerInfoEntity>().eq("user_id",userId));
                // 删除学生信息
                studentInfoDao.delete(new QueryWrapper<StudentInfoEntity>().eq("user_id",userId));
                // 删除用户
                userDao.deleteById(userId);
                redisCache.deleteObject(userId);
                return new ApiResponse<>(200, "注销成功");
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "注销失败");
            }
        }
        return new ApiResponse<>(300, "密码错误");
    }


    /**
     * 电话号码格式校验类
     *
     * @param tel 电话号码
     * @return 校验结果
     */
    public Boolean format(String tel) {
        Matcher matcher = COMPILE.matcher(tel);
        return matcher.matches();
    }

}
