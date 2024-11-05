package com.heima.test;

import com.alibaba.fastjson2.JSON;
import com.heima.infrastructure.persistent.dao.AwardDAO;
import com.heima.infrastructure.persistent.po.Award;
import com.heima.infrastructure.persistent.redis.IRedisService;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class ApiTest {
 @Autowired
 private IRedisService redisService;
    @Test
    public void test() {
//       redisService.setValue("1",3);
//        log.info("测试完成:{}" );
    romanToInt("III");

    }
    public int romanToInt(String s) {
        String[] parts=s.split("");
        int sum=0;
        int[] partsint=new int[parts.length];
        for(int i=0;i<parts.length;i++)
        {
            if(parts[i]=="I"){
                partsint[i]=1;
            }
            if(parts[i]=="V"){
                partsint[i]=5;
            }
            if(parts[i]=="X"){
                partsint[i]=10;
            }
            if(parts[i]=="L"){
                partsint[i]=50;
            }
            if(parts[i]=="C"){
                partsint[i]=100;
            }
            if(parts[i]=="D"){
                partsint[i]=500;
            }
            if(parts[i]=="M"){
                partsint[i]=1000;
            }
        }
        for(int i=0;i<partsint.length;i++){
            if(i!=partsint.length-1&&partsint[i]>=partsint[i+1]){
                sum+=partsint[i];

            }
            else{
                if(i!=partsint.length-1){ sum+=partsint[i+1]- partsint[i];}
                else{sum+=partsint[i];}

            }
        }
        return sum;
    }

}
