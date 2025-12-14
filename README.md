# Category Management API

The flowchart link :
https://github.com/user-attachments/assets/29ee3ee8-fc2d-4d37-a6cc-2545b2ce42d8

## 📋 Overview
A REST API for managing hierarchical categories with infinite depth, built with Spring Boot and PostgreSQL.

## Quick Start

### Prerequisites
- Java 17
- PostgreSQL 
- Maven 

# Clone repository
git clone https://github.com/Divian29/Category-tree-api.git


swagger access : http://localhost:8080/swagger-ui/index.html

Endpoints:
POST /api/categories
Add a new category with optional parent reference.
Body: {"name": "string", "parentId": number}

DELETE /api/categories/{id}
Remove a category and all its descendant categories.

GET /api/categories/{id}/subtree
Fetch a complete category tree starting from the specified ID.

PUT /api/categories/{id}/move
Move a category (and its entire subtree) to a new parent.
Body: {"newParentId": number}


