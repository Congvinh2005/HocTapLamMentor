package com.springmasterclass.study.config;

import com.springmasterclass.study.repository.PatientRepository;
import com.springmasterclass.study.repository.UserRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.flywaydb.core.Flyway;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.*;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;

@Configuration
@EnableTransactionManagement // Bật cơ chế quản lý transaction (@Transactional) cho nhóm cấu hình này
@EnableJpaRepositories(
        basePackages = "com.springmasterclass.study.repository",
        // Chỉ chọn những repository thuộc nhóm user
        includeFilters = @ComponentScan.Filter(
                type = org.springframework.context.annotation.FilterType.ASSIGNABLE_TYPE,
                classes = {UserRepository.class, PatientRepository.class}
        ),
        // Loại trừ rõ ràng những repository thuộc nhóm product để cấu hình user không nhận nhầm
        excludeFilters = @ComponentScan.Filter(
                type = org.springframework.context.annotation.FilterType.ASSIGNABLE_TYPE,
                classes = {
                        com.springmasterclass.study.repository.ProductRepository.class,
                        com.springmasterclass.study.repository.CategoryRepository.class
                }
        ),
        entityManagerFactoryRef = "userEntityManagerFactory", // Gắn các repository trên với EntityManagerFactory của user_db
        transactionManagerRef = "userTransactionManager"      // Gắn các repository trên với TransactionManager của user_db
)
public class UserDatabaseConfig {

    /**
     * Khởi tạo DataSource (kết nối DB) cho user_db.
     * - @Primary: Đánh dấu đây là DataSource mặc định khi Spring cần inject DataSource mà không chỉ định @Qualifier.
     * - @ConfigurationProperties: Tự động đọc các thuộc tính spring.datasource.user.* (jdbc-url, username, password) từ application.properties.
     */
    @Bean
    @Primary
    @ConfigurationProperties(prefix = "spring.datasource.user")
    public DataSource userDataSource(){
        return DataSourceBuilder.create().build();
    }

    /**
     * Khởi tạo EntityManagerFactory (Hibernate/JPA) riêng cho user_db.
     * - @Primary: Là EntityManagerFactory mặc định của ứng dụng.
     * - @DependsOn("userFlyway"): Bắt buộc Flyway chạy migration cho user_db XONG TRƯỚC, rồi Hibernate mới khởi tạo/validate bảng.
     * - packages("...entity.user"): Chỉ quét các @Entity thuộc nhóm user (User, Patient, Checkup).
     * - persistenceUnit("user"): Đặt tên đơn vị persistence để phân biệt với product_db.
     */
    @Bean
    @Primary
    @DependsOn("userFlyway")
    public LocalContainerEntityManagerFactoryBean userEntityManagerFactory(
            EntityManagerFactoryBuilder builder,
            @Qualifier("userDataSource") DataSource dataSource
    ) {
        return builder
                .dataSource(dataSource)
                .packages("com.springmasterclass.study.entity.user")
                .persistenceUnit("user")
                .build();
    }

    /**
     * Khởi tạo TransactionManager quản lý commit / rollback cho các thao tác @Transactional trên user_db.
     * - @Primary: Là TransactionManager mặc định khi dùng @Transactional mà không ghi rõ tên.
     * - @Qualifier("userEntityManagerFactory"): Trỏ chính xác vào EntityManagerFactory của user_db.
     */
    @Bean
    @Primary
    public PlatformTransactionManager userTransactionManager(
            @Qualifier("userEntityManagerFactory") EntityManagerFactory entityManagerFactory
    ) {
        return new JpaTransactionManager(entityManagerFactory);
    }

    /**
     * Khởi tạo và tự động chạy Flyway migration riêng cho user_db.
     * - @Bean(initMethod = "migrate"): Ngay sau khi bean được tạo, Spring tự động gọi hàm migrate() để chạy các file SQL.
     * - locations("db/migration/user"): Chỉ đọc các file migration trong thư mục src/main/resources/db/migration/user.
     * - baselineOnMigrate(true) & baselineVersion("0"): Nếu DB đã có sẵn bảng nhưng chưa có flyway_schema_history,
     *   tự tạo mốc baseline = 0 để vẫn chạy được từ V1 trở đi.
     */
    @Bean(initMethod = "migrate")
    public Flyway userFlyway(@Qualifier("userDataSource") DataSource dataSource) {
        return Flyway.configure()
                .dataSource(dataSource)
                .locations("db/migration/user")
                .baselineOnMigrate(true)
                .baselineVersion("0")
                .load();
    }
}
