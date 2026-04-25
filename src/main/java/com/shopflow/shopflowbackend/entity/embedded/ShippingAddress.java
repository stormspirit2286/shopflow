package com.shopflow.shopflowbackend.entity.embedded;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

/**
 * POJO serialised as JSONB into the orders.shipping_address column.
 * Not an @Embeddable — stored as a single JSON document via
 * {@code @JdbcTypeCode(SqlTypes.JSON)}.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShippingAddress implements Serializable {

    private String fullName;
    private String phone;
    private String street;
    private String ward;
    private String district;
    private String city;
}
