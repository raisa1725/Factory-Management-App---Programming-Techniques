package model;

/**
 * the bill for an order - stores order logs in the log table
 * @param clientName
 * @param productName
 * @param quantity
 * @param total
 */

public record Bill(String clientName, String productName, int quantity, double total) {}
