package org.example.SneakerNT.Service;

import org.example.SneakerNT.DTO.TheKhoDTO;
import org.example.SneakerNT.Dao.TheKhoDao;

import java.util.ArrayList;

public class TheKhoService {
    private TheKhoDao tkd = TheKhoDao.getInstance();
    public ArrayList<TheKhoDTO> Truyxuatbienthe(String key) {
        if (key == null || key.trim().isEmpty()) {
            return tkd.selectAll();
        }
        return tkd.selectByCondition(key.trim());
    }
}
