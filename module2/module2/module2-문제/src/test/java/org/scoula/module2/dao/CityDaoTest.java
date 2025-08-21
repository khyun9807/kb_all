package org.scoula.module2.dao;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.scoula.module2.domain.City;
import org.scoula.module2.util.JDBCUtil;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

class CityDaoTest {
    static Connection conn = null;

    @BeforeAll
    static void init() throws SQLException {
        conn = JDBCUtil.getConnection();
    }

    @AfterAll
    static void finish() throws SQLException {
        conn.close();
        conn = null;
    }

    @Test
    void insert() {
        CityDao dao = new CityDao(conn);
        City city = City.builder()
                .id(100).name("dfadsf").countryCode("MBN")
                .district("kjrea").population(1000)
                .build();
        dao.insert(city);
    }

    @Test
    void selectList() {
        CityDao dao = new CityDao(conn);

        List<City> list = dao.selectList(5);

        for (City city : list) {
            System.out.println(city);
        }
    }

    @Test
    void selectOne() {
        CityDao dao = new CityDao(conn);
        City city = dao.selectOne(1);
        System.out.println(city);
        city = dao.selectOne(4080);
        System.out.println(city);
    }
}