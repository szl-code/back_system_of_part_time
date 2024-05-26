package com.example.back_system;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.back_system.dao.*;
import com.example.back_system.entity.ChatRecordsEntity;
import com.example.back_system.entity.CommentEntity;
import com.example.back_system.entity.PositionEntity;
import com.example.back_system.entity.UserEntity;
import com.example.back_system.service.CommentService;
import com.example.back_system.utils.CosineSimilarityUtils;
import com.example.back_system.utils.UserInformationUtil;
import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.ObjectUtils;
import org.wltea.analyzer.core.IKSegmenter;
import org.wltea.analyzer.core.Lexeme;

import javax.annotation.Resource;
import java.io.IOException;
import java.io.StringReader;
import java.util.*;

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
    void testOr() {
        String senderId = "12";
        String oppositeId = "23";
        List<ChatRecordsEntity> recordList = chatRecordsDao.selectList(new LambdaQueryWrapper<ChatRecordsEntity>()
                .eq(ChatRecordsEntity::getDelFlag,"0")
                .eq(ChatRecordsEntity::getSenderId,senderId)
                .eq(ChatRecordsEntity::getReceiverId,oppositeId)
                .or()
                .eq(ChatRecordsEntity::getSenderId,oppositeId)
                .eq(ChatRecordsEntity::getReceiverId,senderId)
        );
    }

    @Test
    void test7() throws IOException {
        List<PositionEntity> positionEntities = positionDao.selectList(new LambdaQueryWrapper<PositionEntity>()
                .eq(PositionEntity::getStatus, "1")
                .eq(PositionEntity::getDelFlag, "0"));
        String positionInterest = "java工程师";
        HashMap<PositionEntity, Double> positionCosine = new HashMap<>();
        for (PositionEntity position : positionEntities) {
            Double cosine = CosineSimilarityUtils.getCosine(position.getPositionName() + position.getPositionDescription(), positionInterest);
            positionCosine.put(position, cosine);
        }
        // 根据余弦相似度从大到小排序
        List<Map.Entry<PositionEntity, Double>> list = new ArrayList<>(positionCosine.entrySet());
        list.sort((o1, o2) -> o2.getValue().compareTo(o1.getValue()));
        for (Map.Entry<PositionEntity, Double> item : list) {
            System.out.println("key = " + item.getKey());
            System.out.println("value = " + item.getValue());
        }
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

    }

}
