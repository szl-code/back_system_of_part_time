package com.example.back_system.service.impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.EmployerFavoritesDao;
import com.example.back_system.dao.EmployerInfoDao;
import com.example.back_system.dao.UserDao;
import com.example.back_system.dao.UserRoleDao;
import com.example.back_system.entity.*;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.EmployerFilterDTO;
import com.example.back_system.service.EmployerInfoService;
import com.example.back_system.utils.ImageUtil;
import com.example.back_system.utils.UserInformationUtil;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Service("employerInfoService")
public class EmployerInfoServiceImpl extends ServiceImpl<EmployerInfoDao, EmployerInfoEntity> implements EmployerInfoService {

    @Resource
    private EmployerInfoDao employerInfoDao;

    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;

    @Resource
    private UserDao userDao;

    @Resource
    private UserRoleDao userRoleDao;

    @Override
    public ApiResponse<?> getPage(Integer pageNum, Integer pageSize, EmployerInfoEntity employerInfo) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        Page<EmployerInfoEntity> page = new Page<>(pageNum, pageSize);
        try {
            Page<EmployerInfoEntity> employerInfoPage = employerInfoDao.selectPage(page, new QueryWrapper<>(employerInfo));
            if (!employerInfoPage.getRecords().isEmpty()) {
                for (EmployerInfoEntity record : employerInfoPage.getRecords()) {
                    record.setEmployerCertificates(ImageUtil.imagePathAccessible(record.getEmployerCertificates(),
                            "employerInfo"));
                }
            }
            return new ApiResponse<>(200, "查询成功", employerInfoPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getPageByRange(Integer pageNum, Integer pageSize, String field,
                                         List<String> range, String employerInfo) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        Page<EmployerInfoEntity> page = new Page<>(pageNum, pageSize);
        try {
            EmployerInfoEntity info = JSON.parseObject(employerInfo, EmployerInfoEntity.class);
            Page<EmployerInfoEntity> employerInfoPage = employerInfoDao.selectPage(page,
                    new QueryWrapper<>(info).in(field, range));
            if (!employerInfoPage.getRecords().isEmpty()) {
                for (EmployerInfoEntity record : employerInfoPage.getRecords()) {
                    record.setEmployerCertificates(ImageUtil.imagePathAccessible(record.getEmployerCertificates(),
                            "employerInfo"));
                }
            }
            return new ApiResponse<>(200, "查询成功", employerInfoPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getCondition(EmployerInfoEntity employerInfo) {
        try {
            List<EmployerInfoEntity> employerInfoList = employerInfoDao.selectList(new QueryWrapper<>(employerInfo));
            if (!employerInfoList.isEmpty()) {
                for (EmployerInfoEntity item : employerInfoList) {
                    item.setEmployerCertificates(ImageUtil.imagePathAccessible(item.getEmployerCertificates(),
                            "employerInfo"));
                }
            }
            return new ApiResponse<>(200, "查询成功", employerInfoList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getOneById(Serializable employerInfoId) {
        try {
            EmployerInfoEntity employerInfo = employerInfoDao.selectById(employerInfoId);
            if (!ObjectUtils.isEmpty(employerInfo)) {
                employerInfo.setEmployerCertificates(ImageUtil.imagePathAccessible(employerInfo.getEmployerCertificates(),
                        "employerInfo"));
            }
            return new ApiResponse<>(200, "查询成功", employerInfo);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getOneByUserId(Serializable userId) {
        try {
            EmployerInfoEntity employerInfo = employerInfoDao.selectOne(new QueryWrapper<EmployerInfoEntity>().eq("user_id", userId));
            if (!ObjectUtils.isEmpty(employerInfo)) {
                employerInfo.setEmployerCertificates(ImageUtil.imagePathAccessible(employerInfo.getEmployerCertificates(),
                        "employerInfo"));
            }
            return new ApiResponse<>(200, "查询成功", employerInfo);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> addOne(String employerInfoJson, MultipartFile[] fileList) {
        try {
            EmployerInfoEntity employerInfo = JSON.parseObject(employerInfoJson, EmployerInfoEntity.class);
            employerInfo.setCreateBy(UserInformationUtil.userInformation().getUser().getUserId());
            String imagPaths = ImageUtil.imageArrayHandler(fileList, "employerInfo");
            employerInfo.setEmployerCertificates(imagPaths);
            // 生成ID
            employerInfo.setEmployerInfoId(snowflakeIdGenerator.generateId());
            employerInfoDao.insert(employerInfo);
            // 插入成功后，将对应用户状态修改为 4-雇主认证中
            UserEntity user = new UserEntity();
            user.setUserId(employerInfo.getUserId());
            user.setUpdateBy(employerInfo.getCreateBy());
            user.setUpdateTime(employerInfo.getCreateTime());
            user.setStatus("4");
            userDao.updateById(user);
            return new ApiResponse<>(200, "添加成功",user.getStatus());
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> updateOne(String employerInfoJson, MultipartFile[] fileList) {
        try {
            EmployerInfoEntity employerInfo = JSON.parseObject(employerInfoJson, EmployerInfoEntity.class);
            if (!ObjectUtils.isEmpty(fileList)) {
                String imagPaths = ImageUtil.imageArrayHandler(fileList, "employerInfo");
                employerInfo.setEmployerCertificates(imagPaths);
            }
            employerInfo.setUpdateBy(UserInformationUtil.userInformation().getUser().getUserId());
            employerInfoDao.updateById(employerInfo);
            return new ApiResponse<>(200, "修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> agree(String employerInfoId, String updateTime) {
        try {
            EmployerInfoEntity employerInfo = new EmployerInfoEntity();
            employerInfo.setEmployerInfoId(employerInfoId);
            employerInfo.setStatus("1");
            String updateBy = UserInformationUtil.userInformation().getUser().getUserId();
            employerInfo.setUpdateBy(updateBy);
            employerInfo.setUpdateTime(LocalDateTime.parse(updateTime));
            // 同意认证，将雇主认证信息状态改为 1-已认证
            employerInfoDao.updateById(employerInfo);
            // 获取对应用户ID
            String userId = employerInfoDao.selectById(employerInfoId).getUserId();
            // 雇主认证信息认证成功后，修改对应用户状态为 1-已认证，用户类型为 2-雇主用户
            userDao.update(null, new UpdateWrapper<UserEntity>()
                    .set("user_type", "2")
                    .set("status", "1")
                    .set("update_by", updateBy)
                    .set("update_time", employerInfo.getUpdateTime())
                    .eq("user_id", userId));
            // 修改用户角色为 3-雇主认证用户角色
            UserRoleEntity userRole = new UserRoleEntity();
            userRole.setUserId(userId);
            userRole.setRoleId("3");
            userRoleDao.updateById(userRole);
            return new ApiResponse<>(200, "修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> refuse(String employerInfoId, String updateTime) {
        try {
            EmployerInfoEntity employerInfo = new EmployerInfoEntity();
            employerInfo.setEmployerInfoId(employerInfoId);
            String updateBy = UserInformationUtil.userInformation().getUser().getUserId();
            employerInfo.setUpdateBy(updateBy);
            employerInfo.setUpdateTime(LocalDateTime.parse(updateTime));
            employerInfo.setStatus("2");
            // 拒绝认证，将雇主认证信息状态改为 2-认证失败
            employerInfoDao.updateById(employerInfo);
            // 获取对应用户ID
            String userId = employerInfoDao.selectById(employerInfoId).getUserId();
            // 雇主认证信息认证失败后，修改对应用户状态为 0-待认证
            userDao.update(null, new UpdateWrapper<UserEntity>()
                    .set("status", "0")
                    .set("update_by", updateBy)
                    .set("update_time", employerInfo.getUpdateTime())
                    .eq("user_id", userId));
            return new ApiResponse<>(200, "修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> deleteLogical(String delTime, List<String> ids) {
        EmployerInfoEntity employerInfo = new EmployerInfoEntity();
        employerInfo.setDelFlag("1");
        String updateBy = UserInformationUtil.userInformation().getUser().getUserId();
        employerInfo.setUpdateBy(updateBy);
        employerInfo.setUpdateTime(LocalDateTime.parse(delTime));
        for (String id : ids) {
            employerInfo.setEmployerInfoId(id);
            try {
                EmployerInfoEntity employerInfoEntity = employerInfoDao.selectById(id);
                if (ObjectUtils.isEmpty(employerInfoEntity) || employerInfoEntity.getStatus().contentEquals("0"))
                    continue;
                employerInfoDao.updateById(employerInfo);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "逻辑删除成功");
    }

    @Override
    public ApiResponse<?> restore(List<String> ids, String updateTime) {
        EmployerInfoEntity employerInfo = new EmployerInfoEntity();
        employerInfo.setDelFlag("0");
        String updateBy = UserInformationUtil.userInformation().getUser().getUserId();
        employerInfo.setUpdateBy(updateBy);
        employerInfo.setUpdateTime(LocalDateTime.parse(updateTime));
        for (String id : ids) {
            employerInfo.setEmployerInfoId(id);
            try {
                employerInfoDao.updateById(employerInfo);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，还原未全部完成");
            }
        }
        return new ApiResponse<>(200, "还原成功");
    }

    @Resource
    private EmployerFavoritesDao employerFavoritesDao;
    @Override
    public ApiResponse<?> deleteCompletely(List<String> ids) {
        for (String id : ids) {
            try {
                EmployerInfoEntity employerInfoEntity = employerInfoDao.selectById(id);
                employerInfoDao.deleteById(id);
                employerFavoritesDao.delete(new LambdaQueryWrapper<EmployerFavoritesEntity>()
                        .eq(EmployerFavoritesEntity::getEmployerInfoId, id));
                // 获取对应用户ID
                String userId = employerInfoEntity.getUserId();
                // 雇主认证信息删除成功后，修改对应用户状态为 0-待认证，用户类型为 0-未认证用户
                userDao.update(null, new UpdateWrapper<UserEntity>()
                        .set("user_type", "0")
                        .set("status", "0")
                        .set("update_by", UserInformationUtil.userInformation().getUser().getUserId())
                        .set("update_time", LocalDateTime.now())
                        .eq("user_id", userId));
                // 修改用户角色为 1-未认证用户角色
                UserRoleEntity userRole = new UserRoleEntity();
                userRole.setUserId(userId);
                userRole.setRoleId("1");
                userRoleDao.updateById(userRole);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "彻底删除成功");
    }


    @Override
    public ApiResponse<?> currentUserEmployerCertificationSubmit1(EmployerInfoEntity employerInfo) {
        try {
            employerInfo.setUserId(UserInformationUtil.userInformation().getUser().getUserId());
            employerInfo.setCreateBy(employerInfo.getUserId());
            employerInfo.setEmployerCertificates("");
            // 生成ID
            employerInfo.setEmployerInfoId(snowflakeIdGenerator.generateId());
            employerInfoDao.insert(employerInfo);
            // 插入成功后，将对应用户状态修改为 4-雇主认证中
            UserEntity user = new UserEntity();
            user.setUserId(employerInfo.getUserId());
            user.setUpdateBy(employerInfo.getCreateBy());
            user.setUpdateTime(employerInfo.getCreateTime());
            user.setStatus("4");
            userDao.updateById(user);
            return new ApiResponse<>(200, "添加成功",user.getStatus());
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }
    @Override
    public ApiResponse<?> currentUserEmployerCertificationSubmit2(MultipartFile file) {
        try {
            String userId = UserInformationUtil.userInformation().getUser().getUserId();
            String path = ImageUtil.imageHandlerRandom(file, "employerInfo");
            EmployerInfoEntity employerInfo = employerInfoDao.selectOne(new LambdaUpdateWrapper<EmployerInfoEntity>()
                    .eq(EmployerInfoEntity::getUserId, userId));
            String employerCertificates = employerInfo.getEmployerCertificates();
            if("".equals(employerCertificates)) {
                employerInfo.setEmployerCertificates(path);
            } else {
                employerInfo.setEmployerCertificates(employerCertificates+","+path);
            }
            employerInfoDao.updateById(employerInfo);
            return new ApiResponse<>(200, "添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }




    @Override
    public ApiResponse<?> getPageConditionMini(EmployerFilterDTO filter) {
        try {
            Page<EmployerInfoEntity> page = new Page<>(filter.getPageNum(), filter.getPageSize());
            Page<EmployerInfoEntity> positionPage = employerInfoDao.selectPage(page,
                    new MPJLambdaWrapper<EmployerInfoEntity>()
                            .selectAll(EmployerInfoEntity.class)
                            .like(!ObjectUtils.isEmpty(filter.getContext()), EmployerInfoEntity::getName, filter.getContext())
                            .like(!ObjectUtils.isEmpty(filter.getRegion()), EmployerInfoEntity::getAddress, filter.getRegion())
                            .eq(!ObjectUtils.isEmpty(filter.getEmployerType()), EmployerInfoEntity::getEmployerType, filter.getEmployerType())
                            .eq(EmployerInfoEntity::getStatus, "1")
                            .eq(EmployerInfoEntity::getDelFlag, "0"));
            return new ApiResponse<>(200, "查询成功", positionPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }
}
