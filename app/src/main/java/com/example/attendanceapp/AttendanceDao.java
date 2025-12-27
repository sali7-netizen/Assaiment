package com.example.attendanceapp;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.attendanceapp.Attendance;

import java.util.List;

@Dao
public interface AttendanceDao {

    @Insert
    void insert(Attendance attendance);

    @Query("SELECT * FROM attendance_table ORDER BY id DESC")
    List<Attendance> getAllAttendances();
}
