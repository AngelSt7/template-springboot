# 📌 Resumen de relaciones JPA/Hibernate

## 1️⃣ @ManyToOne
- Muchos de esta entidad pertenecen a uno de la otra.
- **Lado dueño de la relación** → aquí va la FK.
- Se coloca en la tabla que tiene la FK.

```java
@ManyToOne(fetch = FetchType.LAZY) // o EAGER
@JoinColumn(name = "user_id", nullable = false) // columna FK
private UserEntity user; // apunta a la entidad relacionada
```

### ✅ Explicación:
- `PostEntity.user` → dueño de la relación.
- `user_id` = columna en la BD para unir tablas.
- `FetchType.LAZY` → carga la relación solo cuando la llamas.

---

## 2️⃣ @OneToMany
- Uno de esta entidad tiene muchos de la otra.
- **Lado inverso de la relación** → no tiene FK, usa `mappedBy`.

```java
@OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
private List<PostEntity> posts = new ArrayList<>();
```

### ✅ Explicación:
- `mappedBy = "user"` → apunta al atributo dueño en la otra entidad (`PostEntity.user`).
- `cascade = CascadeType.ALL` → operaciones (persist, remove…) se propagan automáticamente.
- `orphanRemoval = true` → borra elementos huérfanos si los quitas de la lista.

---

## 3️⃣ @OneToOne
- Una instancia se relaciona con una sola instancia de la otra entidad.
- Solo necesita un lado dueño para la FK:

```java
@OneToOne
@JoinColumn(name = "profile_id")
private ProfileEntity profile;
```

### ✅ Explicación:
- `ProfileEntity` puede ser el dueño o el inverso (`mappedBy`).
- No se necesita lista porque es 1:1.

---

## 🔑 @MapsId - Compartir clave primaria (Shared Primary Key)

Cuando quieres que **la FK también sea la PK** de la entidad (relación 1:1 con PK compartida):

```java
@Entity
public class ProfileEntity {
    @Id
    @Column(name = "user_id")
    private UUID userId;
    
    @OneToOne
    @MapsId  // indica que user_id es tanto PK como FK
    @JoinColumn(name = "user_id")
    private UserEntity user;
}
```

### ✅ Explicación:
- `@MapsId` → le dice a JPA que la PK de `ProfileEntity` es la misma que la FK hacia `UserEntity`.
- **No necesitas generación automática de ID** (`@GeneratedValue`) porque el ID viene de la relación.
- Útil cuando la entidad dependiente **no tiene sentido sin su padre** (ej: Profile sin User).
- La tabla `profile` tendrá `user_id` como PK y FK al mismo tiempo.

### 🔹 Cuándo usar `@MapsId`:
✅ Relación 1:1 donde la entidad hija depende completamente del padre  
✅ Quieres ahorrar una columna (no tener `id` + `user_id` separados)  
✅ Mejora la integridad referencial (no puede haber Profile sin User)

---

## 🟢 ¿Cómo saber quién debe tener el `@JoinColumn`?

**Regla simple:**

❓ **¿En qué tabla quieres que esté la clave foránea (FK)?**

✔️ **Allí va `@JoinColumn`** → Esa entidad es el **dueño de la relación**  
✔️ La **otra entidad** usa `mappedBy = "nombreAtributo"` y opcionalmente `cascade`

---

## 4️⃣ Reglas generales

| Tipo | Dueño | FK | Colección | mappedBy |
|------|-------|-----|-----------|----------|
| `@ManyToOne` | Sí | Sí | ❌ | ❌ |
| `@OneToMany` | No | ❌ | ✅ | Sí (apunta al atributo dueño) |
| `@OneToOne` | Opcional | Sí en dueño | ❌ | Sí, solo en inverso si quieres navegación bidireccional |
| `@OneToOne` + `@MapsId` | Sí | Sí (PK = FK) | ❌ | ❌ |

---

## 5️⃣ Tips clave

1. **Dueño de la relación** → el que tiene la FK en la base de datos.
2. **mappedBy** → apunta al nombre del atributo dueño en la otra entidad.
3. **FK solo se declara en el dueño**, nunca en ambos lados.
4. **List/Set** solo en `@OneToMany` o `@ManyToMany`.
5. **FetchType.LAZY** = cargar cuando se necesite; **EAGER** = cargar siempre.
6. **@MapsId** = usar cuando quieres que la PK y FK sean la misma columna (shared key en 1:1).