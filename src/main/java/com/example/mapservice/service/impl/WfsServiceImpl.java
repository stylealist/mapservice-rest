package com.example.mapservice.service.impl;

import com.example.mapservice.mapper.WfsMapper;
import com.example.mapservice.service.WfsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
@Slf4j
public class WfsServiceImpl implements WfsService {
    private final WfsMapper mapper;

    @Override
    public String convenienceStore(double[] bbox, int limit) {
        return bbox == null ? mapper.convenienceStore()
                : mapper.convenienceStoreByBbox(bbox[0], bbox[1], bbox[2], bbox[3], limit);
    }

    @Override
    public String busStopInfo(double[] bbox, int limit) {
        return bbox == null ? mapper.busStopInfo()
                : mapper.busStopInfoByBbox(bbox[0], bbox[1], bbox[2], bbox[3], limit);
    }

    @Override
    public String cctvInfo(double[] bbox, int limit) {
        return bbox == null ? mapper.cctvInfo()
                : mapper.cctvInfoByBbox(bbox[0], bbox[1], bbox[2], bbox[3], limit);
    }

    @Override
    public String pharmacyInfo(double[] bbox, int limit) {
        return bbox == null ? mapper.pharmacyInfo()
                : mapper.pharmacyInfoByBbox(bbox[0], bbox[1], bbox[2], bbox[3], limit);
    }

    @Override
    public String hospitalInfo(double[] bbox, int limit) {
        return bbox == null ? mapper.hospitalInfo()
                : mapper.hospitalInfoByBbox(bbox[0], bbox[1], bbox[2], bbox[3], limit);
    }

    /** 전국 뷰가 없는 신규 레이어에 bbox 없이 직접 호출됐을 때 쓰는 대한민국 전역 기본 범위(EPSG:3857). */
    private static final double[] KOREA_BBOX = {13800000.0, 3900000.0, 14700000.0, 4700000.0};

    @Override
    public String governmentOfficeInfo(double[] bbox, int limit) {
        return bbox == null ? mapper.governmentOfficeInfo()
                : mapper.governmentOfficeInfoByBbox(bbox[0], bbox[1], bbox[2], bbox[3], limit);
    }

    @Override
    public String schoolInfo(double[] bbox, int limit) {
        double[] b = bbox != null ? bbox : KOREA_BBOX;
        return mapper.schoolInfoByBbox(b[0], b[1], b[2], b[3], limit);
    }

    @Override
    public String parkInfo(double[] bbox, int limit) {
        double[] b = bbox != null ? bbox : KOREA_BBOX;
        return mapper.parkInfoByBbox(b[0], b[1], b[2], b[3], limit);
    }

    @Override
    public String libraryInfo(double[] bbox, int limit) {
        double[] b = bbox != null ? bbox : KOREA_BBOX;
        return mapper.libraryInfoByBbox(b[0], b[1], b[2], b[3], limit);
    }

    @Override
    public String marketInfo(double[] bbox, int limit) {
        double[] b = bbox != null ? bbox : KOREA_BBOX;
        return mapper.marketInfoByBbox(b[0], b[1], b[2], b[3], limit);
    }

    @Override
    public String martInfo(double[] bbox, int limit) {
        double[] b = bbox != null ? bbox : KOREA_BBOX;
        return mapper.martInfoByBbox(b[0], b[1], b[2], b[3], limit);
    }
}
