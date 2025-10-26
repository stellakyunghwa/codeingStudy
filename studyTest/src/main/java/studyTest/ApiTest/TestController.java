package studyTest.ApiTest;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class TestController {

    private final TestMapper testMapper;

    @GetMapping("/users")
    public List<TestDTO> getAllUsers() {
        return testMapper.findAll();
    }
}
