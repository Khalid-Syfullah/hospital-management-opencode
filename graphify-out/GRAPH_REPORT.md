# Graph Report - /Users/khalid/Desktop/hospital-management  (2026-04-25)

## Corpus Check
- Corpus is ~15,089 words - fits in a single context window. You may not need a graph.

## Summary
- 703 nodes · 898 edges · 67 communities detected
- Extraction: 74% EXTRACTED · 26% INFERRED · 0% AMBIGUOUS · INFERRED: 229 edges (avg confidence: 0.8)
- Token cost: 0 input · 0 output

## Community Hubs (Navigation)
- [[_COMMUNITY_Appointment Controller|Appointment Controller]]
- [[_COMMUNITY_Appointment Service|Appointment Service]]
- [[_COMMUNITY_Authentication|Authentication]]
- [[_COMMUNITY_Entity Models|Entity Models]]
- [[_COMMUNITY_Exception Classes|Exception Classes]]
- [[_COMMUNITY_DoctorPatient Repositories|Doctor/Patient Repositories]]
- [[_COMMUNITY_Audit Service|Audit Service]]
- [[_COMMUNITY_Billing Controller|Billing Controller]]
- [[_COMMUNITY_Base Entities|Base Entities]]
- [[_COMMUNITY_Notification Service|Notification Service]]
- [[_COMMUNITY_Pharmacy Repository|Pharmacy Repository]]
- [[_COMMUNITY_Appointment Repository|Appointment Repository]]
- [[_COMMUNITY_Billing Mapper|Billing Mapper]]
- [[_COMMUNITY_Prescription Repository|Prescription Repository]]
- [[_COMMUNITY_Medical Record Repository|Medical Record Repository]]
- [[_COMMUNITY_Community 15|Community 15]]
- [[_COMMUNITY_Community 16|Community 16]]
- [[_COMMUNITY_Community 17|Community 17]]
- [[_COMMUNITY_Community 18|Community 18]]
- [[_COMMUNITY_Community 19|Community 19]]
- [[_COMMUNITY_Community 20|Community 20]]
- [[_COMMUNITY_Community 21|Community 21]]
- [[_COMMUNITY_Community 22|Community 22]]
- [[_COMMUNITY_Community 23|Community 23]]
- [[_COMMUNITY_Community 24|Community 24]]
- [[_COMMUNITY_Community 25|Community 25]]
- [[_COMMUNITY_Community 26|Community 26]]
- [[_COMMUNITY_Community 27|Community 27]]
- [[_COMMUNITY_Community 28|Community 28]]
- [[_COMMUNITY_Community 29|Community 29]]
- [[_COMMUNITY_Community 30|Community 30]]
- [[_COMMUNITY_Community 31|Community 31]]
- [[_COMMUNITY_Community 32|Community 32]]
- [[_COMMUNITY_Community 33|Community 33]]
- [[_COMMUNITY_Community 34|Community 34]]
- [[_COMMUNITY_Community 35|Community 35]]
- [[_COMMUNITY_Community 36|Community 36]]
- [[_COMMUNITY_Community 37|Community 37]]
- [[_COMMUNITY_Community 38|Community 38]]
- [[_COMMUNITY_Community 39|Community 39]]
- [[_COMMUNITY_Community 40|Community 40]]
- [[_COMMUNITY_Community 41|Community 41]]
- [[_COMMUNITY_Community 42|Community 42]]
- [[_COMMUNITY_Community 43|Community 43]]
- [[_COMMUNITY_Community 44|Community 44]]
- [[_COMMUNITY_Community 45|Community 45]]
- [[_COMMUNITY_Community 46|Community 46]]
- [[_COMMUNITY_Community 47|Community 47]]
- [[_COMMUNITY_Community 48|Community 48]]
- [[_COMMUNITY_Community 49|Community 49]]
- [[_COMMUNITY_Community 50|Community 50]]
- [[_COMMUNITY_Community 51|Community 51]]
- [[_COMMUNITY_Community 52|Community 52]]
- [[_COMMUNITY_Community 53|Community 53]]
- [[_COMMUNITY_Community 54|Community 54]]
- [[_COMMUNITY_Community 55|Community 55]]
- [[_COMMUNITY_Community 56|Community 56]]
- [[_COMMUNITY_Community 57|Community 57]]
- [[_COMMUNITY_Community 58|Community 58]]
- [[_COMMUNITY_Community 59|Community 59]]
- [[_COMMUNITY_Community 60|Community 60]]
- [[_COMMUNITY_Community 61|Community 61]]
- [[_COMMUNITY_Community 62|Community 62]]
- [[_COMMUNITY_Community 63|Community 63]]
- [[_COMMUNITY_Community 64|Community 64]]
- [[_COMMUNITY_Community 65|Community 65]]
- [[_COMMUNITY_Community 66|Community 66]]

## God Nodes (most connected - your core abstractions)
1. `UserService` - 12 edges
2. `PatientService` - 12 edges
3. `GlobalExceptionHandler` - 12 edges
4. `AppointmentService` - 11 edges
5. `CustomUserDetails` - 11 edges
6. `AuditService` - 10 edges
7. `PharmacyService` - 9 edges
8. `AppointmentController` - 9 edges
9. `NotificationService` - 9 edges
10. `PatientRepository` - 9 edges

## Surprising Connections (you probably didn't know these)
- `User` --extends--> `BaseEntity`  [EXTRACTED]
  /Users/khalid/Desktop/hospital-management/src/main/java/com/hospital/user/entity/User.java →   _Bridges community 3 → community 2_

## Communities

### Community 0 - "Appointment Controller"
Cohesion: 0.03
Nodes (15): AppointmentController, CancelRequest, AuditController, AuthController, DepartmentController, DoctorController, LabController, MedicalRecordController (+7 more)

### Community 1 - "Appointment Service"
Cohesion: 0.04
Nodes (11): AppointmentService, BedRepository, BillingRepository, BillingService, DepartmentRepository, LabService, MedicalRecordService, PharmacyService (+3 more)

### Community 2 - "Authentication"
Cohesion: 0.05
Nodes (12): AuthService, CustomUserDetails, CustomUserDetailsService, JwtAuthenticationFilter, OncePerRequestFilter, RegisterService, SecurityConfig, User (+4 more)

### Community 3 - "Entity Models"
Cohesion: 0.06
Nodes (18): Appointment, AuditLog, BaseEntity, Bed, BillingInvoice, BillingItem, Department, DispensingRecord (+10 more)

### Community 4 - "Exception Classes"
Cohesion: 0.06
Nodes (8): AccountLockedException, BadRequestException, ConflictException, ForbiddenException, InsufficientStockException, ResourceNotFoundException, RuntimeException, UnauthorizedException

### Community 5 - "Doctor/Patient Repositories"
Cohesion: 0.08
Nodes (3): DoctorRepository, PatientRepository, PatientService

### Community 6 - "Audit Service"
Cohesion: 0.09
Nodes (3): AuditLogMapper, AuditLogRepository, AuditService

### Community 7 - "Billing Controller"
Cohesion: 0.13
Nodes (4): ApiResponse, BillingController, PaymentStatusRequest, GlobalExceptionHandler

### Community 8 - "Base Entities"
Cohesion: 0.09
Nodes (3): BaseEntity, DepartmentService, DoctorService

### Community 9 - "Notification Service"
Cohesion: 0.15
Nodes (2): NotificationRepository, NotificationService

### Community 10 - "Pharmacy Repository"
Cohesion: 0.25
Nodes (1): PharmacyRepository

### Community 11 - "Appointment Repository"
Cohesion: 0.25
Nodes (1): AppointmentRepository

### Community 12 - "Billing Mapper"
Cohesion: 0.32
Nodes (1): BillingMapper

### Community 13 - "Prescription Repository"
Cohesion: 0.33
Nodes (1): PrescriptionRepository

### Community 14 - "Medical Record Repository"
Cohesion: 0.33
Nodes (1): MedicalRecordRepository

### Community 15 - "Community 15"
Cohesion: 0.4
Nodes (1): PharmacyMapper

### Community 16 - "Community 16"
Cohesion: 0.4
Nodes (1): AppointmentMapper

### Community 17 - "Community 17"
Cohesion: 0.4
Nodes (1): CacheConfig

### Community 18 - "Community 18"
Cohesion: 0.4
Nodes (1): RedisConfig

### Community 19 - "Community 19"
Cohesion: 0.4
Nodes (1): NotificationOutboxRepository

### Community 20 - "Community 20"
Cohesion: 0.4
Nodes (1): NotificationMapper

### Community 21 - "Community 21"
Cohesion: 0.4
Nodes (1): DoctorMapper

### Community 22 - "Community 22"
Cohesion: 0.4
Nodes (1): LabOrderRepository

### Community 23 - "Community 23"
Cohesion: 0.4
Nodes (1): LabOrderMapper

### Community 24 - "Community 24"
Cohesion: 0.4
Nodes (1): PrescriptionMapper

### Community 25 - "Community 25"
Cohesion: 0.4
Nodes (1): UserMapper

### Community 26 - "Community 26"
Cohesion: 0.4
Nodes (1): DepartmentMapper

### Community 27 - "Community 27"
Cohesion: 0.4
Nodes (1): PatientMapper

### Community 28 - "Community 28"
Cohesion: 0.4
Nodes (1): WardMapper

### Community 29 - "Community 29"
Cohesion: 0.4
Nodes (1): BedMapper

### Community 30 - "Community 30"
Cohesion: 0.4
Nodes (1): MedicalRecordMapper

### Community 31 - "Community 31"
Cohesion: 0.5
Nodes (1): HospitalApplication

### Community 32 - "Community 32"
Cohesion: 0.5
Nodes (1): DispensingRecordRepository

### Community 33 - "Community 33"
Cohesion: 0.5
Nodes (1): AsyncConfig

### Community 34 - "Community 34"
Cohesion: 0.5
Nodes (1): SwaggerConfig

### Community 35 - "Community 35"
Cohesion: 0.5
Nodes (1): AuditingConfig

### Community 36 - "Community 36"
Cohesion: 0.67
Nodes (1): MedicationResponse

### Community 37 - "Community 37"
Cohesion: 0.67
Nodes (1): MedicationRequest

### Community 38 - "Community 38"
Cohesion: 0.67
Nodes (1): AppointmentRequest

### Community 39 - "Community 39"
Cohesion: 0.67
Nodes (1): AppointmentResponse

### Community 40 - "Community 40"
Cohesion: 0.67
Nodes (1): RegisterRequest

### Community 41 - "Community 41"
Cohesion: 0.67
Nodes (1): LoginRequest

### Community 42 - "Community 42"
Cohesion: 0.67
Nodes (1): NotificationResponse

### Community 43 - "Community 43"
Cohesion: 0.67
Nodes (1): NotificationRequest

### Community 44 - "Community 44"
Cohesion: 0.67
Nodes (1): DoctorRequest

### Community 45 - "Community 45"
Cohesion: 0.67
Nodes (1): DoctorResponse

### Community 46 - "Community 46"
Cohesion: 0.67
Nodes (1): LabOrderResponse

### Community 47 - "Community 47"
Cohesion: 0.67
Nodes (1): LabOrderRequest

### Community 48 - "Community 48"
Cohesion: 0.67
Nodes (1): PrescriptionResponse

### Community 49 - "Community 49"
Cohesion: 0.67
Nodes (1): PrescriptionRequest

### Community 50 - "Community 50"
Cohesion: 0.67
Nodes (1): UserResponse

### Community 51 - "Community 51"
Cohesion: 0.67
Nodes (1): UserRequest

### Community 52 - "Community 52"
Cohesion: 0.67
Nodes (1): DepartmentRequest

### Community 53 - "Community 53"
Cohesion: 0.67
Nodes (1): DepartmentResponse

### Community 54 - "Community 54"
Cohesion: 0.67
Nodes (1): AuditLogResponse

### Community 55 - "Community 55"
Cohesion: 0.67
Nodes (1): PatientResponse

### Community 56 - "Community 56"
Cohesion: 0.67
Nodes (1): PatientRequest

### Community 57 - "Community 57"
Cohesion: 0.67
Nodes (1): WardResponse

### Community 58 - "Community 58"
Cohesion: 0.67
Nodes (1): BedResponse

### Community 59 - "Community 59"
Cohesion: 0.67
Nodes (1): WardRequest

### Community 60 - "Community 60"
Cohesion: 0.67
Nodes (1): BedRequest

### Community 61 - "Community 61"
Cohesion: 0.67
Nodes (1): MedicalRecordRequest

### Community 62 - "Community 62"
Cohesion: 0.67
Nodes (1): MedicalRecordResponse

### Community 63 - "Community 63"
Cohesion: 0.67
Nodes (1): BillingInvoiceRequest

### Community 64 - "Community 64"
Cohesion: 0.67
Nodes (1): BillingItemResponse

### Community 65 - "Community 65"
Cohesion: 0.67
Nodes (1): BillingItemRequest

### Community 66 - "Community 66"
Cohesion: 0.67
Nodes (1): BillingInvoiceResponse

## Knowledge Gaps
- **Thin community `Notification Service`** (16 nodes): `NotificationRepository.java`, `NotificationService.java`, `NotificationRepository`, `.countByUser_IdAndIsReadFalse()`, `.findByUser_IdAndIsReadFalse()`, `.findByUser_IdOrderByCreatedAtDesc()`, `NotificationService`, `.createNotification()`, `.createOutboxEvent()`, `.getNotificationsByUser()`, `.getUnreadCount()`, `.markAllAsRead()`, `.markAsRead()`, `.sendNotificationEmailAsync()`, `NotificationRepository.java`, `NotificationService.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Pharmacy Repository`** (8 nodes): `PharmacyRepository.java`, `PharmacyRepository`, `.findByCategory()`, `.findByExpiringSoon()`, `.findByLowStock()`, `.findByName()`, `.checkLowStock()`, `PharmacyRepository.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Appointment Repository`** (8 nodes): `AppointmentRepository.java`, `AppointmentRepository`, `.findByDoctorAndDateRange()`, `.findByDoctorAndStatus()`, `.findByIdempotencyKey()`, `.findByPatientId()`, `.getAppointmentsByDoctor()`, `AppointmentRepository.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Billing Mapper`** (8 nodes): `BillingMapper.java`, `BillingMapper`, `.getPatientName()`, `.toItemEntities()`, `.toItemEntity()`, `.toItemResponse()`, `.toItemResponses()`, `BillingMapper.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Prescription Repository`** (6 nodes): `PrescriptionRepository.java`, `PrescriptionRepository`, `.findByDoctorId()`, `.findByPatientId()`, `.findByPatientIdAndStatus()`, `PrescriptionRepository.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Medical Record Repository`** (6 nodes): `MedicalRecordRepository.java`, `MedicalRecordRepository`, `.findByDoctorId()`, `.findByPatientIdOrderByVisitDateDesc()`, `.getMedicalRecordsByPatient()`, `MedicalRecordRepository.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 15`** (5 nodes): `PharmacyMapper.java`, `PharmacyMapper`, `.toEntity()`, `.toResponse()`, `PharmacyMapper.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 16`** (5 nodes): `AppointmentMapper.java`, `AppointmentMapper`, `.toEntity()`, `.toResponse()`, `AppointmentMapper.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 17`** (5 nodes): `CacheConfig`, `.caffeineCacheManager()`, `.testCacheManager()`, `CacheConfig.java`, `CacheConfig.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 18`** (5 nodes): `RedisConfig.java`, `RedisConfig`, `.cacheManager()`, `.redisTemplate()`, `RedisConfig.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 19`** (5 nodes): `NotificationOutboxRepository.java`, `NotificationOutboxRepository`, `.findByStatus()`, `.findByStatusOrderByCreatedAt()`, `NotificationOutboxRepository.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 20`** (5 nodes): `NotificationMapper.java`, `NotificationMapper`, `.toEntity()`, `.toResponse()`, `NotificationMapper.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 21`** (5 nodes): `DoctorMapper.java`, `DoctorMapper`, `.toEntity()`, `.toResponse()`, `DoctorMapper.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 22`** (5 nodes): `LabOrderRepository.java`, `LabOrderRepository`, `.findByPatientId()`, `.findByStatus()`, `LabOrderRepository.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 23`** (5 nodes): `LabOrderMapper.java`, `LabOrderMapper`, `.toEntity()`, `.toResponse()`, `LabOrderMapper.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 24`** (5 nodes): `PrescriptionMapper.java`, `PrescriptionMapper`, `.toEntity()`, `.toResponse()`, `PrescriptionMapper.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 25`** (5 nodes): `UserMapper.java`, `UserMapper`, `.toEntity()`, `.toResponse()`, `UserMapper.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 26`** (5 nodes): `DepartmentMapper.java`, `DepartmentMapper`, `.toEntity()`, `.toResponse()`, `DepartmentMapper.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 27`** (5 nodes): `PatientMapper.java`, `PatientMapper`, `.toEntity()`, `.toResponse()`, `PatientMapper.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 28`** (5 nodes): `WardMapper.java`, `WardMapper.java`, `WardMapper`, `.toEntity()`, `.toResponse()`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 29`** (5 nodes): `BedMapper`, `.toEntity()`, `.toResponse()`, `BedMapper.java`, `BedMapper.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 30`** (5 nodes): `MedicalRecordMapper.java`, `MedicalRecordMapper`, `.toEntity()`, `.toResponse()`, `MedicalRecordMapper.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 31`** (4 nodes): `HospitalApplication`, `.main()`, `HospitalApplication.java`, `HospitalApplication.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 32`** (4 nodes): `DispensingRecordRepository`, `.findByPrescriptionId()`, `DispensingRecordRepository.java`, `DispensingRecordRepository.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 33`** (4 nodes): `AsyncConfig`, `.taskExecutor()`, `AsyncConfig.java`, `AsyncConfig.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 34`** (4 nodes): `SwaggerConfig.java`, `SwaggerConfig`, `.customOpenAPI()`, `SwaggerConfig.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 35`** (4 nodes): `AuditingConfig`, `.auditorProvider()`, `AuditingConfig.java`, `AuditingConfig.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 36`** (3 nodes): `MedicationResponse`, `MedicationResponse.java`, `MedicationResponse.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 37`** (3 nodes): `MedicationRequest`, `MedicationRequest.java`, `MedicationRequest.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 38`** (3 nodes): `AppointmentRequest.java`, `AppointmentRequest`, `AppointmentRequest.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 39`** (3 nodes): `AppointmentResponse.java`, `AppointmentResponse`, `AppointmentResponse.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 40`** (3 nodes): `RegisterRequest.java`, `RegisterRequest`, `RegisterRequest.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 41`** (3 nodes): `LoginRequest.java`, `LoginRequest`, `LoginRequest.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 42`** (3 nodes): `NotificationResponse.java`, `NotificationResponse`, `NotificationResponse.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 43`** (3 nodes): `NotificationRequest.java`, `NotificationRequest`, `NotificationRequest.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 44`** (3 nodes): `DoctorRequest.java`, `DoctorRequest`, `DoctorRequest.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 45`** (3 nodes): `DoctorResponse.java`, `DoctorResponse`, `DoctorResponse.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 46`** (3 nodes): `LabOrderResponse.java`, `LabOrderResponse`, `LabOrderResponse.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 47`** (3 nodes): `LabOrderRequest.java`, `LabOrderRequest`, `LabOrderRequest.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 48`** (3 nodes): `PrescriptionResponse.java`, `PrescriptionResponse`, `PrescriptionResponse.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 49`** (3 nodes): `PrescriptionRequest.java`, `PrescriptionRequest`, `PrescriptionRequest.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 50`** (3 nodes): `UserResponse.java`, `UserResponse`, `UserResponse.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 51`** (3 nodes): `UserRequest.java`, `UserRequest`, `UserRequest.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 52`** (3 nodes): `DepartmentRequest.java`, `DepartmentRequest`, `DepartmentRequest.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 53`** (3 nodes): `DepartmentResponse.java`, `DepartmentResponse`, `DepartmentResponse.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 54`** (3 nodes): `AuditLogResponse.java`, `AuditLogResponse`, `AuditLogResponse.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 55`** (3 nodes): `PatientResponse.java`, `PatientResponse`, `PatientResponse.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 56`** (3 nodes): `PatientRequest.java`, `PatientRequest`, `PatientRequest.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 57`** (3 nodes): `WardResponse.java`, `WardResponse.java`, `WardResponse`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 58`** (3 nodes): `BedResponse`, `BedResponse.java`, `BedResponse.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 59`** (3 nodes): `WardRequest.java`, `WardRequest.java`, `WardRequest`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 60`** (3 nodes): `BedRequest`, `BedRequest.java`, `BedRequest.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 61`** (3 nodes): `MedicalRecordRequest.java`, `MedicalRecordRequest`, `MedicalRecordRequest.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 62`** (3 nodes): `MedicalRecordResponse.java`, `MedicalRecordResponse`, `MedicalRecordResponse.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 63`** (3 nodes): `BillingInvoiceRequest.java`, `BillingInvoiceRequest`, `BillingInvoiceRequest.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 64`** (3 nodes): `BillingItemResponse.java`, `BillingItemResponse`, `BillingItemResponse.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 65`** (3 nodes): `BillingItemRequest.java`, `BillingItemRequest`, `BillingItemRequest.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 66`** (3 nodes): `BillingInvoiceResponse.java`, `BillingInvoiceResponse`, `BillingInvoiceResponse.java`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `User` connect `Authentication` to `Entity Models`?**
  _High betweenness centrality (0.045) - this node is a cross-community bridge._
- **Should `Appointment Controller` be split into smaller, more focused modules?**
  _Cohesion score 0.03 - nodes in this community are weakly interconnected._
- **Should `Appointment Service` be split into smaller, more focused modules?**
  _Cohesion score 0.04 - nodes in this community are weakly interconnected._
- **Should `Authentication` be split into smaller, more focused modules?**
  _Cohesion score 0.05 - nodes in this community are weakly interconnected._
- **Should `Entity Models` be split into smaller, more focused modules?**
  _Cohesion score 0.06 - nodes in this community are weakly interconnected._
- **Should `Exception Classes` be split into smaller, more focused modules?**
  _Cohesion score 0.06 - nodes in this community are weakly interconnected._
- **Should `Doctor/Patient Repositories` be split into smaller, more focused modules?**
  _Cohesion score 0.08 - nodes in this community are weakly interconnected._