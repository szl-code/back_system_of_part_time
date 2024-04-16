package com.example.back_system;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.back_system.dao.*;
import com.example.back_system.entity.CommentEntity;
import com.example.back_system.entity.UserEntity;
import com.example.back_system.pojo.CommentDTO;
import com.example.back_system.service.CommentService;
import com.github.yulichang.query.MPJQueryWrapper;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import net.sf.jsqlparser.expression.DateTimeLiteralExpression;
import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SpringBootTest
class BackSystemApplicationTests {

    @Resource
    private ChatRecordsDao chatRecordsDao;

    @Resource
    private CommentDao commentDao;

    @Resource
    private EmployerInfoDao employerInfoDao;

    @Resource
    private NotificationDao notificationDao;

    @Resource
    private PermissionDao permissionDao;

    @Resource
    private PositionDao positionDao;

    @Resource
    private PositionFavoritesDao positionFavoritesDao;

    @Resource
    private PositionTypeDao positionTypeDao;

    @Resource
    private ResumeDao resumeDao;

    @Resource
    private ResumeFavoritesDao resumeFavoritesDao;

    @Resource
    private RoleDao roleDao;

    @Resource
    private RolePermissionDao rolePermissionDao;

    @Resource
    private StudentInfoDao studentInfoDao;

    @Resource
    private UserDao userDao;

    @Resource
    private UserRoleDao userRoleDao;

    @Resource
    private CommentService commentService;

    @Test
    void test6() {
        List<UserEntity> page = userDao.selectList(
                new LambdaQueryWrapper<UserEntity>().eq(UserEntity::getDelFlag, "2"));
        System.out.println("page = " + page);
    }

    @Test
    void testMapChange() {
        Map<Object, Object> map = new HashMap<>();
        map.put("commentId","123");
        map.put("message","八戒");
        map.put("score","666");
        map.put("createTime","-999999999-01-01T00:00:00");

        CommentDTO map1 = new ModelMapper().map(map, CommentDTO.class);
        System.out.println("map1 = " + map1);
    }

    @Test
    void testJoin() {
//        List<CommentEntity> commentEntities = commentDao.selectList(new QueryWrapper<>());
//        List<CommentDTO> commentDTOS = new ArrayList<>();
//        ModelMapper modelMapper = new ModelMapper();
//        for (CommentEntity commentEntity : commentEntities) {
//            UserEntity student = userDao.selectById(commentEntity.getStudentId());
//            UserEntity employer = userDao.selectById(commentEntity.getEmployerId());
//            CommentDTO map = modelMapper.map(commentEntity, CommentDTO.class);
//            map.setStudentNickname(student.getNickname());
//            map.setStudentAvatar(student.getAvatar());
//            map.setEmployerNickname(employer.getNickname());
//            map.setEmployerAvatar(employer.getAvatar());
//            commentDTOS.add(map);
//        }
//
//        System.out.println("commentDTOS = " + commentDTOS);

//        Page<CommentDTO> commentDTOPage = commentDao.selectJoinPage(new Page<>(1, 1), CommentDTO.class,
//                new MPJLambdaWrapper<CommentEntity>()
//                        .selectAll(CommentEntity.class)
//                        .selectAs("user1", UserEntity::getNickname, CommentDTO::getStudentUsername)
//                        .selectAs("user1", UserEntity::getAvatar, CommentDTO::getStudentAvatar)
//                        .selectAs("user2", UserEntity::getNickname, CommentDTO::getEmployerUsername)
//                        .selectAs("user2", UserEntity::getAvatar, CommentDTO::getEmployerAvatar)
//                        .leftJoin(UserEntity.class, "user1", UserEntity::getUserId, CommentEntity::getStudentId)
//                        .leftJoin(UserEntity.class, "user2", UserEntity::getUserId, CommentEntity::getEmployerId));
//
//        System.out.println("commentDTOPage = " + commentDTOPage);
    }

    @Test
    void contextLoads() {

//        增
        commentService.save(new CommentEntity());

//        删
        commentService.remove(new QueryWrapper<>());
        commentService.removeById("11");
        commentService.removeByIds(new ArrayList<>());
        commentService.removeByMap(new HashMap<>());

//        改
        commentService.update();
        commentService.update(new QueryWrapper<>());
        commentService.updateById(new CommentEntity());

//        查
        commentService.getById("111");
        commentService.list();
        commentService.list(new QueryWrapper<>());


//        List<ChatRecordsEntity> entities = chatRecordsEntityDao.selectList(new QueryWrapper<>());
//        for (ChatRecordsEntity entity : entities) {
//            System.out.println("entity = " + entity);
//        }
//
//        System.out.println("---------------------------------------------------------------------------------");
//        LocalDateTime now = LocalDateTime.now();
//        ChatRecordsEntity chatRecordsEntity = new ChatRecordsEntity();
//        chatRecordsEntity.setCreateTime(now);
//        chatRecordsEntity.setMessage("你叉叉！！！");
//        chatRecordsEntity.setReceiverId("6789");
//        chatRecordsEntity.setSenderId("1234");
//        chatRecordsEntityDao.insert(chatRecordsEntity);
//        List<ChatRecordsEntity> entities2 = chatRecordsEntityDao.selectList(new QueryWrapper<>());
//        for (ChatRecordsEntity entity : entities2) {
//            System.out.println("entity = " + entity);
//        }
//
//        System.out.println("---------------------------------------------------------------------------------");
//        chatRecordsEntityDao.delete(new QueryWrapper<ChatRecordsEntity>().eq("message","你叉叉！！！"));
//        List<ChatRecordsEntity> entities3 = chatRecordsEntityDao.selectList(new QueryWrapper<>());
//        for (ChatRecordsEntity entity : entities3) {
//            System.out.println("entity = " + entity);
//        }
//
//        System.out.println("---------------------------------------------------------------------------------");
//        ChatRecordsEntity chatRecordsEntity2 = new ChatRecordsEntity();
//        chatRecordsEntity2.setRecordId("1");
//        chatRecordsEntity2.setMessage("叫你关机，你不关机！！！");
//        chatRecordsEntityDao.updateById(chatRecordsEntity2);
//        List<ChatRecordsEntity> entities4 = chatRecordsEntityDao.selectList(new QueryWrapper<>());
//        for (ChatRecordsEntity entity : entities4) {
//            System.out.println("entity = " + entity);
//        }


//        List<CommentEntity> entities = commentEntityDao.selectList(new QueryWrapper<>());
//        for (CommentEntity entity : entities) {
//            System.out.println("entity = " + entity);
//        }

//        List<EmployerInfoEntity> entities = employerInfoEntityDao.selectList(new QueryWrapper<>());
//        for (EmployerInfoEntity entity : entities) {
//            System.out.println("entity = " + entity);
//        }

//        List<NotificationEntity> entities = notificationEntityDao.selectList(new QueryWrapper<>());
//        for (NotificationEntity entity : entities) {
//            System.out.println("entity = " + entity);
//        }

//        List<PermissionEntity> entities = permissionEntityDao.selectList(new QueryWrapper<>());
//        for (PermissionEntity entity : entities) {
//            System.out.println("entity = " + entity);
//        }

//        List<PositionEntity> entities = positionEntityDao.selectList(new QueryWrapper<>());
//        for (PositionEntity entity : entities) {
//            System.out.println("entity = " + entity);
//        }

//        List<PositionFavoritesEntity> entities = positionFavoritesEntityDao.selectList(new QueryWrapper<>());
//        for (PositionFavoritesEntity entity : entities) {
//            System.out.println("entity = " + entity);
//        }

//        List<PositionTypeEntity> entities = positionTypeEntityDao.selectList(new QueryWrapper<>());
//        for (PositionTypeEntity entity : entities) {
//            System.out.println("entity = " + entity);
//        }

//        List<ResumeEntity> entities = resumeEntityDao.selectList(new QueryWrapper<>());
//        for (ResumeEntity entity : entities) {
//            System.out.println("entity = " + entity);
//        }

//        List<ResumeFavoritesEntityDao> entities = resumeFavoritesEntityDao.selectList(new QueryWrapper<>());
//        for (ResumeFavoritesEntityDao entity : entities) {
//            System.out.println("entity = " + entity);
//        }

//        List<RoleEntity> entities = roleEntityDao.selectList(new QueryWrapper<>());
//        for (RoleEntity entity : entities) {
//            System.out.println("entity = " + entity);
//        }

//        List<RolePermissionEntity> entities = rolePermissionEntityDao.selectList(new QueryWrapper<>());
//        for (RolePermissionEntity entity : entities) {
//            System.out.println("entity = " + entity);
//        }

//        List<StudentInfoEntity> entities = studentInfoEntityDao.selectList(new QueryWrapper<>());
//        for (StudentInfoEntity entity : entities) {
//            System.out.println("entity = " + entity);
//        }

//        List<UserEntity> entities = userEntityDao.selectList(new QueryWrapper<>());
//        for (UserEntity entity : entities) {
//            System.out.println("entity = " + entity);
//        }

//        List<UserRoleEntity> entities = userRoleEntityDao.selectList(new QueryWrapper<>());
//        for (UserRoleEntity entity : entities) {
//            System.out.println("entity = " + entity);
//        }

    }

}
