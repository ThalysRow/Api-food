package com.api_food.Algaworks_Food.api.controller;

import com.api_food.Algaworks_Food.api.dto.input.RestaurantInput;
import com.api_food.Algaworks_Food.api.dto.output.PaymentMethodOutput;
import com.api_food.Algaworks_Food.api.dto.output.RestaurantOutput;
import com.api_food.Algaworks_Food.api.dto.output.UserOutput;
import com.api_food.Algaworks_Food.domain.service.RestaurantService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Tag(name = "Restaurants", description = "Manage restaurants")
@RestController
@RequestMapping("/restaurants")
@RequiredArgsConstructor
public class RestaurantController {
    private final RestaurantService restaurantService;

    @Operation(summary = "Create a restaurant")
    @PostMapping("/add")
    @ResponseStatus(HttpStatus.CREATED)
    public RestaurantOutput newRestaurant(@Valid @RequestBody RestaurantInput input){
        return  restaurantService.newRestaurant(input);
    }

    @Operation(summary = "Find restaurant by ID")
    @GetMapping("/{id}")
    public ResponseEntity<RestaurantOutput> findRestaurant(@PathVariable UUID id){
        RestaurantOutput restaurant = restaurantService.findRestaurantById(id);

        return ResponseEntity.ok().cacheControl(CacheControl.noCache()).body(restaurant);
    }

    @Operation(summary = "List all restaurants")
    @GetMapping("/all")
    @ResponseStatus(HttpStatus.OK)
    public List<RestaurantOutput> listRestaurants(){
        return restaurantService.listRestaurants();
    }

    @Operation(summary = "Update a restaurant")
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public RestaurantOutput updateRestaurant(@PathVariable UUID id,
                                                                @Valid @RequestBody RestaurantInput input){
       return restaurantService.updateRestaurant(id, input);
    }

    @Operation(summary = "Delete a restaurant (409 if in use)")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteRestaurant(@PathVariable UUID id){
        restaurantService.deleteRestaurant(id);
    }

    @Operation(summary = "Activate a restaurant")
    @PutMapping("/{id}/activate")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void restaurantOn(@PathVariable UUID id){
        restaurantService.activateRestaurant(id);
    }

    @Operation(summary = "Deactivate a restaurant")
    @DeleteMapping("/{id}/deactivate")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void restaurantOff(@PathVariable UUID id){
        restaurantService.deactivateRestaurant(id);
    }

    @Operation(summary = "List the payment methods of a restaurant")
    @GetMapping("/{id}/payment-method/all")
    @ResponseStatus(HttpStatus.OK)
    public List<PaymentMethodOutput> restaurantPaymentMethods(@PathVariable UUID id){
       return restaurantService.restaurantListPaymentMethods(id);
    }

    @Operation(summary = "Remove a payment method from a restaurant")
    @DeleteMapping("/{restaurantId}/payment-method/{paymentMethodId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void restaurantRemovePaymentMethod(@PathVariable UUID restaurantId, @PathVariable int paymentMethodId){
        restaurantService.restaurantRemovePaymentMethod(restaurantId, paymentMethodId);
    }

    @Operation(summary = "Add a payment method to a restaurant")
    @PutMapping("/{restaurantId}/payment-method/{paymentMethodId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void restaurantAddPaymentMethod(@PathVariable UUID restaurantId, @PathVariable int paymentMethodId){
        restaurantService.restaurantAddPaymentMethod(restaurantId, paymentMethodId);
    }

    @Operation(summary = "Open a restaurant")
    @PutMapping("/{id}/open")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void restaurantOpen(@PathVariable UUID id){
        restaurantService.restaurantOpen(id);
    }

    @Operation(summary = "Close a restaurant")
    @PutMapping("/{id}/close")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void restaurantClose(@PathVariable UUID id){
        restaurantService.closeRestaurant(id);
    }

    @Operation(summary = "List the responsible users of a restaurant")
    @GetMapping("/{id}/responsibles")
    @ResponseStatus(HttpStatus.OK)
    public List<UserOutput> listResponsiblesForRestaurant(@PathVariable UUID id){
        return restaurantService.listResponsiblesUsersForRestaurant(id);
    }

    @Operation(summary = "Add a responsible user to a restaurant")
    @PutMapping("/{restaurantId}/responsibles/{userId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void addResponsibleUser(@PathVariable UUID restaurantId, @PathVariable UUID userId){
        restaurantService.addResponsibleUser(restaurantId, userId);
    }

    @Operation(summary = "Remove a responsible user from a restaurant")
    @DeleteMapping("/{restaurantId}/responsibles/{userId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeResponsibleUser(@PathVariable UUID restaurantId, @PathVariable UUID userId){
        restaurantService.removeResponsibleUser(restaurantId, userId);
    }

    @Operation(summary = "Activate several restaurants")
    @PutMapping("/activates")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void activateRestaurants(@RequestBody List<UUID> restaurantsIds){
        restaurantService.activateRestaurants(restaurantsIds);
    }

    @Operation(summary = "Deactivate several restaurants")
    @DeleteMapping("/activates")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deactivateRestaurants(@RequestBody List<UUID> restaurantsIds){
        restaurantService.deactivateRestaurants(restaurantsIds);
    }
}
