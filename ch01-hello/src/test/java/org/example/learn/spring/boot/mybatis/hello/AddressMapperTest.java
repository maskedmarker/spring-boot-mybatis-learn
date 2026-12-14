package org.example.learn.spring.boot.mybatis.hello;

import org.example.learn.spring.boot.mybatis.hello.dao.mapper.AddressMapper;
import org.example.learn.spring.boot.mybatis.hello.model.Address;
import org.example.learn.spring.boot.mybatis.hello.util.JsonUtils;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Spring Boot 默认 会从 src/test/resources/application.properties 读取配置，不需要额外配置
 * 如果你发现测试中没有正确加载 application.properties，可以 显式指定：
 * @TestPropertySource(locations = "classpath:application.yml")
 */
@SpringBootTest
public class AddressMapperTest {

    @Autowired
    private AddressMapper addressMapper;

    @Test
    @Order(1)
    public void test0() {
        Address address = new Address();
        address.setName("zhengzhou");
        int count = addressMapper.save(address);
        System.out.println("count = " + count);
    }

    @Test
    @Order(2)
    public void test1() {
        List<Address> addressList = addressMapper.findAll();
        String toJsonStr = JsonUtils.toJsonStr(addressList);
        System.out.println("toJsonStr = " + toJsonStr);
    }

    @Test
    @Order(3)
    public void test2() {
        Address address = addressMapper.findById(1);
        String toJsonStr = JsonUtils.toJsonStr(address);
        System.out.println("toJsonStr = " + toJsonStr);
    }
}
