package com.springmasterclass.study.config;

import com.springmasterclass.study.repository.CategoryRepository;
import com.springmasterclass.study.repository.PatientRepository;
import com.springmasterclass.study.repository.ProductRepository;
import com.springmasterclass.study.repository.UserRepository;
import jakarta.persistence.EntityManagerFactory;
import org.flywaydb.core.Flyway;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.FilterType;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;

@Configuration
@EnableTransactionManagement // Bật cơ chế quản lý transaction (@Transactional) cho nhóm cấu hình product
@EnableJpaRepositories(
        basePackages = "com.springmasterclass.study.repository",
        // Chỉ chọn những repository thuộc nhóm product
        includeFilters = @ComponentScan.Filter(
                type = FilterType.ASSIGNABLE_TYPE,
                classes = {ProductRepository.class, CategoryRepository.class}
        ),
        // Loại trừ rõ ràng những repository thuộc nhóm user để cấu hình product không nhận nhầm
        excludeFilters = @ComponentScan.Filter(
                type = FilterType.ASSIGNABLE_TYPE,
                classes = {UserRepository.class, PatientRepository.class}
        ),
        entityManagerFactoryRef = "productEntityManagerFactory", // Gắn các repository trên với EntityManagerFactory của product_db
        transactionManagerRef = "productTransactionManager"      // Gắn các repository trên với TransactionManager của product_db
)
public class ProductDatabaseConfig {

    /**
     * Khởi tạo DataSource (kết nối DB) cho product_db.
     * - KHÔNG gắn @Primary vì userDataSource đã là DataSource mặc định.
     * - @ConfigurationProperties: Tự động đọc các thuộc tính spring.datasource.product.* (jdbc-url, username, password) từ application.properties.
     */
    @Bean
    @ConfigurationProperties(prefix = "spring.datasource.product")
    public DataSource productDataSource() {
        return DataSourceBuilder.create().build();
    }

    /**
     * Khởi tạo EntityManagerFactory (Hibernate/JPA) riêng cho product_db.
     * - @DependsOn("productFlyway"): Bắt buộc Flyway chạy migration cho product_db XONG TRƯỚC, rồi Hibernate mới khởi tạo/validate bảng.
     * - packages("...entity.product"): Chỉ quét các @Entity thuộc nhóm product (Product, Category).
     * - persistenceUnit("product"): Đặt tên đơn vị persistence để phân biệt với user_db.
     */
    @Bean
    @DependsOn("productFlyway")
    public LocalContainerEntityManagerFactoryBean productEntityManagerFactory(
            EntityManagerFactoryBuilder builder,
            @Qualifier("productDataSource") DataSource dataSource
    ) {
        return builder
                .dataSource(dataSource)
                .packages("com.springmasterclass.study.entity.product")
                .persistenceUnit("product")
                .build();
    }

    /**
     * Khởi tạo TransactionManager quản lý commit / rollback cho các thao tác @Transactional trên product_db.
     * - Khi dùng @Transactional cho các service của Product/Category, nhớ chỉ định: @Transactional("productTransactionManager").
     * - @Qualifier("productEntityManagerFactory"): Trỏ chính xác vào EntityManagerFactory của product_db.
     */
    @Bean
    public PlatformTransactionManager productTransactionManager(
            @Qualifier("productEntityManagerFactory") EntityManagerFactory entityManagerFactory
    ) {
        return new JpaTransactionManager(entityManagerFactory);
    }

    /**
     * Khởi tạo và tự động chạy Flyway migration riêng cho product_db.
     * - @Bean(initMethod = "migrate"): Ngay sau khi bean được tạo, Spring tự động gọi hàm migrate() để chạy các file SQL.
     * - locations("db/migration/product"): Chỉ đọc các file migration trong thư mục src/main/resources/db/migration/product.
     * - baselineOnMigrate(true) & baselineVersion("0"): Nếu DB đã có sẵn bảng nhưng chưa có flyway_schema_history,
     *   tự tạo mốc baseline = 0 để vẫn chạy được từ V1 trở đi.
     */
    @Bean(initMethod = "migrate")
    public Flyway productFlyway(@Qualifier("productDataSource") DataSource dataSource) {
        return Flyway.configure()
                .dataSource(dataSource)
                .locations("db/migration/product")
                .baselineOnMigrate(true)
                .baselineVersion("0")
                .load();
    }
}
