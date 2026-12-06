package com.api_food.Algaworks_Food.api.controller;

import com.api_food.Algaworks_Food.api.dto.input.GroupInput;
import com.api_food.Algaworks_Food.api.dto.output.GroupOutput;
import com.api_food.Algaworks_Food.api.dto.output.PermissionsOutput;
import com.api_food.Algaworks_Food.domain.service.GroupService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Groups", description = "Manage groups")
@RestController
@RequestMapping("/groups")
@RequiredArgsConstructor
public class GroupController {
    private final GroupService groupService;

    @Operation(summary = "Create a group")
    @PostMapping("/new")
    @ResponseStatus(HttpStatus.CREATED)
    public GroupOutput addGroup(@Valid @RequestBody GroupInput input){
        return groupService.newGroup(input);
    }

    @Operation(summary = "Find group by ID")
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public GroupOutput findGroup(@PathVariable int id){
        return groupService.findGroupById(id);
    }

    @Operation(summary = "List all groups")
    @GetMapping("/all")
    @ResponseStatus(HttpStatus.OK)
    public List<GroupOutput> listAllGroups(){
        return groupService.listAllGroups();
    }

    @Operation(summary = "Update a group")
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public GroupOutput updateGroup(@PathVariable int id, @Valid @RequestBody GroupInput input){
       return groupService.updateGroup(id, input);
    }

    @Operation(summary = "Delete a group")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGroup(@PathVariable int id){
        groupService.deleteGroup(id);
    }

    @Operation(summary = "List the permissions of a group")
    @GetMapping("{groupId}/permissions")
    @ResponseStatus(HttpStatus.OK)
    public List<PermissionsOutput> listGroupPermissions(@PathVariable int groupId){
        return groupService.listGroupPermissions(groupId);
    }

    @Operation(summary = "Remove a permission from a group")
    @DeleteMapping("/{groupId}/permissions/{permissionId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeGroupPermissions(@PathVariable int groupId, @PathVariable int permissionId){
        groupService.removeGroupPermissions(groupId, permissionId);
    }

    @Operation(summary = "Add a permission to a group")
    @PutMapping("/{groupId}/permissions/{permissionId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void addGroupPermissions(@PathVariable int groupId, @PathVariable int permissionId){
        groupService.addGroupPermissions(groupId, permissionId);
    }
}
