package com.api_food.Algaworks_Food.api.controller;

import com.api_food.Algaworks_Food.api.dto.input.PhotoUpdateInput;
import com.api_food.Algaworks_Food.api.dto.output.PhotoOutput;
import com.api_food.Algaworks_Food.domain.service.PhotoProductService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.UUID;

@Tag(name = "Product photos", description = "Manage product photos")
@RestController
@RequestMapping("restaurants/{restaurantId}/products/{productId}/photo")
@RequiredArgsConstructor
public class RestaurantProductPhotoController {

    private final PhotoProductService photoProductService;

    @Operation(summary = "Upload or replace the photo of a product")
    @PutMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.OK)
    public PhotoOutput updatePhoto(@PathVariable UUID restaurantId,
                                  @PathVariable int productId,
                                  @Valid PhotoUpdateInput photo){

        return photoProductService.save(photo, restaurantId, productId);
    }

    @Operation(summary = "Remove the photo of a product")
    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removePhoto(@PathVariable UUID restaurantId, @PathVariable int productId){
        photoProductService.removePhoto(restaurantId, productId);
    }

    @Operation(summary = "Get the photo data of a product")
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public PhotoOutput findPhotoById(@PathVariable UUID restaurantId, @PathVariable int productId){
        return photoProductService.findPhotoById(restaurantId, productId);
    }

    @Operation(summary = "Download the photo file of a product")
    @GetMapping(produces = {MediaType.IMAGE_JPEG_VALUE, MediaType.IMAGE_PNG_VALUE})
    public ResponseEntity<?> servePhotoFile(@PathVariable UUID restaurantId, @PathVariable int productId,
                                            @RequestHeader(name = "accept") String acceptHeader){
            PhotoOutput photo = photoProductService.findPhotoWithMediaValidation(restaurantId,productId, acceptHeader);

            return ResponseEntity.status(HttpStatus.FOUND).location(URI.create(photo.getUrl())).build();
    }

}
