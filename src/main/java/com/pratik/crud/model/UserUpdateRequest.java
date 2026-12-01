package com.pratik.crud.model;

/**
 * Update payload. The id only selects the existing record. Only name and sal are copied onto it.
 */
public record UserUpdateRequest(int id, String name, String sal) {
}
