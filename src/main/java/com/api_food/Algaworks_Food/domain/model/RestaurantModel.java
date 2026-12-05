package com.api_food.Algaworks_Food.domain.model;

import com.api_food.Algaworks_Food.domain.exception.custom.RestaurantClosedException;
import com.api_food.Algaworks_Food.utils.Formatter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Table(name = "restaurants")
public class RestaurantModel {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @EqualsAndHashCode.Include
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(name = "delivery_fee", nullable = false)
    private BigDecimal deliveryFee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false)
    private KitchenModel kitchen;

    @Column(nullable = false)
    private Boolean active = Boolean.TRUE;

    @Column(nullable = false)
    private Boolean open = Boolean.TRUE;

    @Embedded
    private AddressModel address;

    @Column(nullable = false, columnDefinition = "datetime")
    @CreationTimestamp
    private OffsetDateTime dateCreated;

    @Column(nullable = false, columnDefinition = "datetime")
    @UpdateTimestamp
    private OffsetDateTime dateUpdated;

    @ManyToMany
    @JoinTable(name = "restaurant_paymentMethods", joinColumns = @JoinColumn(name = "restaurant_id"),
            inverseJoinColumns = @JoinColumn(name = "payment_method_id"))
    private List<PaymentMethodModel> paymentMethods;

    @OneToMany(mappedBy = "restaurant")
    private List<ProductModel> products;

    @OneToMany(mappedBy = "restaurant")
    private List<OrderModel> orders;

    @ManyToMany(mappedBy = "restaurants")
    @JsonIgnore
    private List<UserModel> users;

    public static RestaurantModel createRestaurant(String name, BigDecimal deliveryFee,
                                                   KitchenModel kitchen, AddressModel address) {

        RestaurantModel restaurant = new RestaurantModel();

        restaurant.setName(Formatter.string(name));
        restaurant.setDeliveryFee(deliveryFee);
        restaurant.setKitchen(kitchen);
        restaurant.setAddress(address);
        restaurant.setActive(Boolean.TRUE);
        restaurant.setOpen(Boolean.TRUE);
        restaurant.setDateCreated(OffsetDateTime.now());
        restaurant.setDateUpdated(OffsetDateTime.now());

        return restaurant;
    }

    public void open(){
        this.open = true;
        this.dateUpdated = OffsetDateTime.now();
    }

    public void close(){
        this.open = false;
        this.dateUpdated = OffsetDateTime.now();
    }

    public void activate() {
        this.active = true;
    }

    public void deactivate(){
        this.active = false;
    }

    public boolean addPaymentMethod(PaymentMethodModel paymentMethod){
        return getPaymentMethods().add(paymentMethod);
    }

    public boolean removePaymentMethod(PaymentMethodModel paymentMethod){
        return getPaymentMethods().remove(paymentMethod);
    }

    public boolean acceptsPaymentMethod(PaymentMethodModel paymentMethod){
        return getPaymentMethods().contains(paymentMethod);
    }

    public void openAndActivated(){
        if (!this.getOpen() || !this.getActive()){
            throw new RestaurantClosedException(this.getName());
        }
    }
}
