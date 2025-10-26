package studyTest.ApiTest;

import org.apache.ibatis.annotations.Mapper;

import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface TestMapper {
    List<TestDTO> findAll();
}