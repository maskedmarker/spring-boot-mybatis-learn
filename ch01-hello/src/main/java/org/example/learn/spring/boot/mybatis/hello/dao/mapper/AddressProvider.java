package org.example.learn.spring.boot.mybatis.hello.dao.mapper;

public class AddressProvider {

    public String findById(Integer id){
        return "SELECT id, name, create_time, update_time FROM t_address WHERE id = #{id}";
    }
}
