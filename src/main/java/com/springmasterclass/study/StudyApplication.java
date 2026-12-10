package com.springmasterclass.study;


import org.apache.catalina.startup.Tomcat;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.tomcat.TomcatWebServer;
import org.springframework.context.annotation.Conditional;

import javax.sql.DataSource;
import java.util.Date;

@SpringBootApplication
public class StudyApplication{
    public static void main(String[] args) {
        SpringApplication.run(StudyApplication.class, args);
    }



}
