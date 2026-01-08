package cn.chrelyonly.getuitest;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GetuiTestApplication {

    public static void main(String[] args) {
        TestPushApi testPushApi = new TestPushApi();
        testPushApi.test();
//        SpringApplication.run(GetuiTestApplication.class, args);
    }

}
