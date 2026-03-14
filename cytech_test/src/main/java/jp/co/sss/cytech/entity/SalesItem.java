package jp.co.sss.cytech.entity;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "sales_items")
public class SalesItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sale_item_id")
    private Integer saleItemId;

    @Column(name = "product_id", nullable = false)
    private Integer productId;

    @Column(name = "company_id", nullable = false)
    private Integer companyId;

    @Column(name = "sale_name", nullable = false)
    private String saleName;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "discount_rate", nullable = false)
    private Integer discountRate;

    @Column(name = "sales_img_path", nullable = false)
    private String salesImgPath;

    @Column(name = "start_month")
    private Timestamp startMonth;

    @Column(name = "end_month")
    private Timestamp endMonth;

    @Column(name = "created_at", nullable = false)
    private Timestamp createdAt;

    @Column(name = "updated_at", nullable = false)
    private Timestamp updatedAt;

    public Integer getSaleItemId() {
        return saleItemId;
    }

    public Integer getProductId() {
        return productId;
    }

    public Integer getCompanyId() {
        return companyId;
    }

    public String getSaleName() {
        return saleName;
    }

    public String getDescription() {
        return description;
    }

    public Integer getDiscountRate() {
        return discountRate;
    }

    public String getSalesImgPath() {
        return salesImgPath;
    }

    public Timestamp getStartMonth() {
        return startMonth;
    }

    public Timestamp getEndMonth() {
        return endMonth;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public Timestamp getUpdatedAt() {
        return updatedAt;
    }
}