package org.example.learn.spring.boot.mybatis.hello.dao.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.SelectProvider;
import org.example.learn.spring.boot.mybatis.hello.model.Address;
import org.example.learn.spring.boot.mybatis.hello.model.User;

import java.util.List;
import java.util.Map;

@Mapper
public interface AddressMapper {

    @Select("SELECT id, name, create_time, update_time FROM t_address")
    List<Address> findAll();

    @Insert("insert into t_address (name) values ( #{name} )")
    int save(Address address);

    @SelectProvider(type = AddressProvider.class, method = "findById")
    Address findById(Integer id);
}
