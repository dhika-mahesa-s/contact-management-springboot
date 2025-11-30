# User API Spec

## Register User

Endpoint : POST /api/users

Request Body: 

```json
{
  "username" : "dhika",
  "password" : "rahasia",
  "nama": "Dhika Mahesa"
}
```

Response Body (Success):

```json
{
  "data" : "OK"
}
```

Response Body (Failed):

```json
{
  "errors": "Username must not blank, ???"
}
```

## Login User

Endpoint : POST /api/auth/login

Request Body:

```json
{
  "username" : "dhika",
  "password" : "rahasia"
}
```

Response Body (Success):

```json
{
  "data" : {
    "token" : "TOKEN",
    "expiredAT" : 234234234234 // milisecond 
  }
}
```

Response Body (Failed, 401):

```json
{
  "errors": "Username or password is incorrect"
}
```

## Update User

Endpoint : PATCH /api/users/current

Request Header:
- X-API-TOKEN: Token (Mandatory) 

Request Body:

```json
{
  "name" : "Dhika Mahesa", //put if only want to update name
  "password" : "new password" //put if only want to update password
}
```

Response Body (Success):

```json
{
  "data" : {
    "username" : "dhika",
    "name" : "Dhika Mahesa"
  }
}
```

Response Body (Failed):

```json
{
  "errors": "Unauthorized"
}
```

## Get User

Endpoint : GET /api/users/current

Request Header:
- X-API-TOKEN: Token (Mandatory)

Response Body (Success):

```json
{
  "data" : {
    "username" : "dhika",
    "name" : "Dhika Mahesa"
  }
}
```

Response Body (Failed):

```json
{
  "errors": "Unauthorized"
}
```

## Logout User

Endpoint: DELETE api/auth/logout

Request Header:
- X-API-TOKEN: Token (Mandatory) 

Response Body (Success):

```json
{
  "data" : "OK"
}
```