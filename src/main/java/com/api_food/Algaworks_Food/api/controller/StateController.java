package com.api_food.Algaworks_Food.api.controller;

import com.api_food.Algaworks_Food.api.dto.input.StateInput;
import com.api_food.Algaworks_Food.api.dto.output.StateOutput;
import com.api_food.Algaworks_Food.domain.service.StateService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "States", description = "Manage states")
@RestController
@RequestMapping("/states")
@RequiredArgsConstructor
public class StateController {
    private final StateService stateService;

    @Operation(summary = "Create a state")
    @PostMapping("/new")
    @ResponseStatus(HttpStatus.CREATED)
    public StateOutput newState(@Valid @RequestBody StateInput input) {
        return stateService.createNewState(input);
    }

    @Operation(summary = "Find state by ID")
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public StateOutput findStateById(@PathVariable int id) {
        return stateService.findStateById(id);
    }

    @Operation(summary = "List all states")
    @GetMapping("/all")
    @ResponseStatus(HttpStatus.OK)
    public List<StateOutput> listStates() {
      return stateService.listStates();
    }

    @Operation(summary = "Update a state")
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public StateOutput updateState(@PathVariable int id, @Valid @RequestBody StateInput input) {
       return stateService.updateState(id, input);
    }

    @Operation(summary = "Delete a state")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteState(@PathVariable int id) {
        stateService.delState(id);
    }
}
