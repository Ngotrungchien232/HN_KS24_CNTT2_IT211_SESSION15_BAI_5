# Phan 1 - Phan tich logic

## 1. @RestController

`@RestController` la su ket hop cua `@Controller` va `@ResponseBody`.

- `@Controller` danh dau class la noi xu ly cac request HTTP.
- `@ResponseBody` bao Spring tu dong chuyen ket qua tra ve cua method thanh JSON (thong qua Jackson) va ghi thang vao HTTP response body, khong render HTML.

Ket qua: moi method ben trong class do tra ve object Java, Spring tu chuyen thanh JSON.

```java
@RestController
public class AuthController {
    // moi method tra ve JSON tu dong
}
```

---

## 2. @RequestBody

`@RequestBody` bao Spring doc noi dung JSON tu HTTP request body va tu dong anh xa vao object Java tuong ung.

Vi du: client gui JSON len:
```json
{ "username": "alice", "password": "123" }
```

Spring tu chuyen JSON do thanh object `RegisterRequest` nho `@RequestBody`:

```java
public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
    // request.getUsername() => "alice"
}
```

Khong co `@RequestBody`, Spring se khong doc duoc du lieu JSON tu body.

---

## 3. ResponseEntity

`ResponseEntity` la class trong Spring dung de tuy chinh toan bo HTTP response, gom:
- **HTTP Status Code**: 200, 201, 401, 409,...
- **Headers**: neu can
- **Body**: noi dung JSON tra ve

Vi du:
```java
return ResponseEntity.status(201).body(new ApiResponse("Dang ky thanh cong"));
return ResponseEntity.status(409).body(new ApiResponse("Username da ton tai"));
return ResponseEntity.status(401).body(new ApiResponse("Sai thong tin dang nhap"));
```

Viec dung `ResponseEntity` giup API tra ve dung HTTP status code theo quy tac nghiep vu, giup phia client (mobile, SPA) xu ly phan hoi chinh xac.

---

## Tong ket

| Thanh phan | Vai tro |
|---|---|
| `@RestController` | Danh dau class xu ly request, tu dong tra ve JSON |
| `@RequestBody` | Doc JSON tu request body, anh xa vao object Java |
| `ResponseEntity` | Tuy chinh HTTP status code va body tra ve |
