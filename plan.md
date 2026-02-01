 
# Functional Specification Document

## 1. Introduction

### 1.1 Purpose
This document defines the functional requirements of an Academic Multi-User Video Streaming and Management System developed using **Java Swing, JavaFX, Apache ANT, and Oracle Database**. The system demonstrates desktop application development, database integration, multimedia handling, user interaction, and moderation mechanisms for academic purposes.

### 1.2 Scope
The system allows multiple authenticated users to upload, manage, stream, comment on, report, and download video content. Videos are stored as **BLOB objects in Oracle Database** for academic demonstration of large object handling. Administrators oversee moderation, reporting, statistics, and system governance.

> This project is strictly academic and not intended for production-scale media delivery.

### 1.3 Definitions and Acronyms
- **UI:** User Interface  
- **DAO:** Data Access Object  
- **EDT:** Event Dispatch Thread  
- **JDBC:** Java Database Connectivity  
- **FX:** JavaFX  
- **BLOB:** Binary Large Object  

---

## 2. System Overview

### 2.1 System Description
The system is a Java desktop application that:  
- Authenticates multiple users with role-based access  
- Stores video metadata and video files as BLOBs in Oracle Database  
- Streams video content using buffered, chunk-based processing  
- Supports user interaction through comments and reports  
- Allows controlled downloading of video content  

> The use of Oracle BLOB storage is adopted for academic demonstration only to illustrate large object storage and retrieval via JDBC.

### 2.2 High-Level Architecture
- **Presentation Layer:** Java Swing UI + embedded JavaFX MediaPlayer  
- **Service Layer:** Authentication, authorization, playback coordination, moderation logic  
- **Data Access Layer:** JDBC-based DAO components  
- **Storage Layer:** Oracle Database (metadata + BLOB video content)  

---

## 3. User Roles

### 3.1 Standard User
- Authenticate into the system  
- Upload video files  
- Manage (edit/delete) videos they own  
- Stream permitted videos  
- Download videos they own  
- Comment on videos  
- Edit or delete their own comments  
- Report inappropriate videos  
- View personal playback and download statistics  

### 3.2 Administrator
- Authenticate with administrative privileges  
- Manage all users and roles  
- Manage all videos regardless of ownership  
- Review and act on user reports  
- Delete reported videos  
- Moderate and delete comments  
- View system-wide statistics  
- Download any video  
- Perform and log administrative actions  

---

## 4. Functional Requirements

### 4.1 User Authentication and Authorization
- **FR-01:** The system shall require users to authenticate using a username and password.  
- **FR-02:** User credentials shall be validated against Oracle Database records.  
- **FR-03:** The system shall assign roles (Standard User or Administrator) upon authentication.  
- **FR-04:** Access to system features shall be restricted based on user role and content ownership.  

### 4.2 Video Management
- **FR-05:** The system shall allow authenticated users to upload video files.  
- **FR-06:** Uploaded videos shall be stored as BLOB objects in Oracle Database.  
- **FR-07:** Each video shall be associated with an owning user account.  
- **FR-08:** Users shall be able to edit metadata of videos they own.  
- **FR-09:** Users shall be able to delete videos they own.  
- **FR-10:** Administrators shall be able to manage all videos.  

### 4.3 Video Playback
- **FR-11:** The system shall allow users to stream videos they have permission to access.  
- **FR-12:** Video playback shall support play, pause, resume, and stop controls.  
- **FR-13:** Video playback shall be implemented using buffered, chunk-based BLOB streaming.  
- **FR-14:** Playback operations shall not block the Swing Event Dispatch Thread.  

### 4.4 Video Download
- **FR-15:** The system shall allow users to download videos they own.  
- **FR-16:** Administrators shall be able to download any video.  
- **FR-17:** Video downloads shall be performed using chunk-based BLOB streaming.  
- **FR-18:** Each download event shall be recorded for auditing and statistics.  

### 4.5 Comments
- **FR-19:** The system shall allow users to post comments on videos.  
- **FR-20:** Comments shall be linked to both the video and the commenting user.  
- **FR-21:** Users shall be able to edit or delete their own comments.  
- **FR-22:** Administrators shall be able to delete any comment.  

### 4.6 User Reporting and Moderation
- **FR-23:** The system shall allow users to report videos with a specified reason.  
- **FR-24:** Reports shall be stored with references to the reporting user and reported video.  
- **FR-25:** Administrators shall be able to review all reports.  
- **FR-26:** Administrators shall be able to delete reported videos.  
- **FR-27:** All administrative moderation actions shall be logged.  

### 4.7 Statistics and Tracking
- **FR-28:** The system shall record video playback events.  
- **FR-29:** The system shall record video download events.  
- **FR-30:** Users shall be able to view their own activity statistics.  
- **FR-31:** Administrators shall be able to view system-wide usage statistics.  

### 4.8 Error Handling
- **FR-32:** The system shall handle missing or inaccessible video data gracefully.  
- **FR-33:** User-friendly error messages shall be displayed instead of application crashes.  

---

## 5. Non-Functional Requirements

### 5.1 Performance
- UI responsiveness must be maintained during database and media operations.  
- BLOB operations must use streaming techniques to reduce memory usage.  

### 5.2 Security
- Passwords must be stored using secure hashing mechanisms.  
- Database access shall follow the principle of least privilege.  

### 5.3 Reliability
- Media and database resources shall be properly released after use.  
- Administrative actions shall be auditable.  

### 5.4 Maintainability
- The system shall follow layered architecture principles.  
- Code shall be modular and well-documented.  

---

## 6. Constraints
- Desktop-only application  
- Oracle Database used for metadata and BLOB storage  
- Suitable for small-to-medium video files only  
- Apache ANT used as build tool  

---

## 7. Assumptions
- Users operate in a controlled academic environment  
- Uploaded videos comply with supported formats (MP4 / H.264)  
- Adequate local storage is available for temporary playback and downloads  

---

## 8. Out of Scope
- Large-scale or high-concurrency streaming  
- Adaptive bitrate streaming (HLS, DASH)  
- External authentication providers  
- Web or mobile clients  

---

## 9. Database Schema (Oracle)

### 9.1 Overview
The database schema supports:  
- Multi-user authentication and role-based authorization  
- Video storage using Oracle BLOB  
- User-generated comments and reports  
- Download and playback tracking  
- Administrative moderation and audit logging  

The schema is designed to reflect functional requirements and support ownership and access control.

### 9.2 ERD Overview
Main entities and relationships:  
- Users (1) — (M) Videos  
- Users (1) — (M) Comments  
- Videos (1) — (M) Comments  
- Users (1) — (M) Video Reports  
- Videos (1) — (M) Video Reports  
- Users (1) — (M) Download Logs  
- Videos (1) — (M) Download Logs  
- Users (1) — (M) Playback Logs  
- Videos (1) — (M) Playback Logs  
- Users (1) — (M) Admin Actions  

### 9.3 Schema Definition (Oracle SQL)

#### 9.3.1 Roles Table
```sql
CREATE TABLE roles (
    role_id NUMBER GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
    role_name VARCHAR2(50) NOT NULL UNIQUE
);

```

#### 9.3.2 Users Table
```sql
CREATE TABLE users (
    user_id NUMBER GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
    username VARCHAR2(50) NOT NULL UNIQUE,
    password_hash VARCHAR2(255) NOT NULL,
    role_id NUMBER NOT NULL,
    created_at TIMESTAMP DEFAULT SYSTIMESTAMP,
    CONSTRAINT fk_users_role FOREIGN KEY (role_id) REFERENCES roles(role_id)
);
```

#### 9.3.3 Videos Table (BLOB Storage)
```sql
CREATE TABLE videos (
    video_id NUMBER GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
    owner_user_id NUMBER NOT NULL,
    title VARCHAR2(255) NOT NULL,
    description VARCHAR2(1000),
    file_name VARCHAR2(255) NOT NULL,
    file_size NUMBER,
    duration_seconds NUMBER,
    video_blob BLOB NOT NULL,
    created_at TIMESTAMP DEFAULT SYSTIMESTAMP,
    CONSTRAINT fk_videos_owner FOREIGN KEY (owner_user_id) REFERENCES users(user_id)
);
```

#### 9.3.4 Comments Table
```sql
CREATE TABLE comments (
    comment_id NUMBER GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
    video_id NUMBER NOT NULL,
    user_id NUMBER NOT NULL,
    content VARCHAR2(2000) NOT NULL,
    created_at TIMESTAMP DEFAULT SYSTIMESTAMP,
    updated_at TIMESTAMP,
    CONSTRAINT fk_comments_video FOREIGN KEY (video_id) REFERENCES videos(video_id),
    CONSTRAINT fk_comments_user FOREIGN KEY (user_id) REFERENCES users(user_id)
);
```

#### 9.3.5 Video Reports Table
```sql
CREATE TABLE video_reports (
    report_id NUMBER GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
    video_id NUMBER NOT NULL,
    reported_by_user_id NUMBER NOT NULL,
    reason VARCHAR2(1000) NOT NULL,
    report_status VARCHAR2(20) DEFAULT 'PENDING',
    reported_at TIMESTAMP DEFAULT SYSTIMESTAMP,
    resolved_at TIMESTAMP,
    CONSTRAINT fk_reports_video FOREIGN KEY (video_id) REFERENCES videos(video_id),
    CONSTRAINT fk_reports_user FOREIGN KEY (reported_by_user_id) REFERENCES users(user_id)
);
```

#### 9.3.6 Download Logs Table
```sql
CREATE TABLE download_logs (
    download_id NUMBER GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
    video_id NUMBER NOT NULL,
    user_id NUMBER NOT NULL,
    downloaded_at TIMESTAMP DEFAULT SYSTIMESTAMP,
    CONSTRAINT fk_download_video FOREIGN KEY (video_id) REFERENCES videos(video_id),
    CONSTRAINT fk_download_user FOREIGN KEY (user_id) REFERENCES users(user_id)
);
```

#### 9.3.7 Playback Logs Table
```sql
CREATE TABLE playback_logs (
    playback_id NUMBER GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
    video_id NUMBER NOT NULL,
    user_id NUMBER NOT NULL,
    started_at TIMESTAMP DEFAULT SYSTIMESTAMP,
    ended_at TIMESTAMP,
    watched_seconds NUMBER,
    CONSTRAINT fk_playback_video FOREIGN KEY (video_id) REFERENCES videos(video_id),
    CONSTRAINT fk_playback_user FOREIGN KEY (user_id) REFERENCES users(user_id)
);
```

#### 9.3.8 Admin Actions Table
```sql
CREATE TABLE admin_actions (
    action_id NUMBER GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
    admin_user_id NUMBER NOT NULL,
    video_id NUMBER,
    action_type VARCHAR2(50) NOT NULL,
    action_details VARCHAR2(1000),
    action_time TIMESTAMP DEFAULT SYSTIMESTAMP,
    CONSTRAINT fk_admin_user FOREIGN KEY (admin_user_id) REFERENCES users(user_id)
);
```

#### 9.4 Additional Constraints & Indexes (Recommended)
```sql
CREATE INDEX idx_videos_owner ON videos(owner_user_id);
CREATE INDEX idx_comments_video ON comments(video_id);
CREATE INDEX idx_reports_video ON video_reports(video_id);
CREATE INDEX idx_downloads_user ON download_logs(user_id);
CREATE INDEX idx_playback_user ON playback_logs(user_id);
```