# Adress API Spec

## Create Adress

Endpoint: POST /api/contacts/{idContact}/adresses

Request Header:
- X-API-TOKEN: Token (Mandatory)

Request Body:

```json
{
  "street" : "Jalan apa",
  "city" : "Kota",
  "province" : "provinsi",
  "country" : "Negara",
  "postalCode" : "12313"
}
```

Response Body (Success):

```json
{
  "data" : {
    "id" : "randomstring",
    "street" : "Jalan apa",
    "city" : "Kota",
    "province" : "provinsi",
    "country" : "Negara",
    "postalCode" : "12313"
  }
}
```

Respon Body (Failed):

```json
{
  "errors" : "Contact is not found"
}
```

## Update Adress

Endpoint: PUT /api/contacts/{idContact}/adresses/{idAdress}

Request Header:
- X-API-TOKEN: Token (Mandatory)

Request Body:

```json
{
  "street" : "Jalan apa",
  "city" : "Kota",
  "province" : "provinsi",
  "country" : "Negara",
  "postalCode" : "12313"
}
```

Response Body (Success):

```json
{
  "data" : {
    "id" : "randomstring",
    "street" : "Jalan apa",
    "city" : "Kota",
    "province" : "provinsi",
    "country" : "Negara",
    "postalCode" : "12313"
  }
}
```

Respon Body (Failed):

```json
{
  "errors" : "Adress is not found"
}
```

## Get Adress

Endpoint: GET /api/contacts/{idContact}/adresses/{idAdress}

Request Header:
- X-API-TOKEN: Token (Mandatory)

Response Body (Success):

```json
{
  "data" : {
    "id" : "randomstring",
    "street" : "Jalan apa",
    "city" : "Kota",
    "province" : "provinsi",
    "country" : "Negara",
    "postalCode" : "12313"
  }
}
```

Respon Body (Failed):

```json
{
  "errors" : "Adress is not found"
}
```

## Remove Adress

Endpoint: DELETE /api/contacts/{idContact}/adresses/{idAdress}

Request Header:
- X-API-TOKEN: Token (Mandatory)

Response Body (Success):

```json
{
  "data" : "OK"
}
```

Respon Body (Failed):

```json
{
  "errors" : "Adress is not found"
}
```

## List Adress

Endpoint: GET /api/contacts/{idContact}/adresses

Request Header:
- X-API-TOKEN: Token (Mandatory)

Response Body (Success):

```json
{
  "data" : [
    {
    "id" : "randomstring",
    "street" : "Jalan apa",
    "city" : "Kota",
    "province" : "provinsi",
    "country" : "Negara",
    "postalCode" : "12313"
    }
  ]
}
```

Respon Body (Failed):

```json
{
  "errors" : "Contact is not found"
}
```