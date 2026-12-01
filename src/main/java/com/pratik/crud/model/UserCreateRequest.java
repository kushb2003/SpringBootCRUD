package com.pratik.crud.model;

/**
 * Fields a client may set when registering a user. The id is not included:
 * the database always generates it, so a client cannot overwrite an existing record.
 */
public record UserCreateRequest(String name, String sal) {
}
