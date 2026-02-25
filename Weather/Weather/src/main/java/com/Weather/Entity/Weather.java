package com.Weather.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "weather")
public class Weather {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime datetime_utc;
    private String _conds;
    private Integer _dewptm;
    private Integer _fog;
    private Integer _hail;
    private Double _heatindexm;
    private Integer _hum;
    private Double _precipm;
    private Integer _pressurem;
    private Integer _rain;
    private Integer _snow;
    private Integer _tempm;
    private Integer _thunder;
    private Integer _tornado;
    private Double _vism;
    private Integer _wdird;
    private String _wdire;
    private Double _wgustm;
    private Double _windchillm;
    private Double _wspdm;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getDatetime_utc() {
        return datetime_utc;
    }

    public void setDatetime_utc(LocalDateTime datetime_utc) {
        this.datetime_utc = datetime_utc;
    }

    public String get_conds() {
        return _conds;
    }

    public void set_conds(String _conds) {
        this._conds = _conds;
    }

    public Integer get_dewptm() {
        return _dewptm;
    }

    public void set_dewptm(Integer _dewptm) {
        this._dewptm = _dewptm;
    }

    public Integer get_fog() {
        return _fog;
    }

    public void set_fog(Integer _fog) {
        this._fog = _fog;
    }

    public Integer get_hail() {
        return _hail;
    }

    public void set_hail(Integer _hail) {
        this._hail = _hail;
    }

    public Double get_heatindexm() {
        return _heatindexm;
    }

    public void set_heatindexm(Double _heatindexm) {
        this._heatindexm = _heatindexm;
    }

    public Integer get_hum() {
        return _hum;
    }

    public void set_hum(Integer _hum) {
        this._hum = _hum;
    }

    public Double get_precipm() {
        return _precipm;
    }

    public void set_precipm(Double _precipm) {
        this._precipm = _precipm;
    }

    public Integer get_pressurem() {
        return _pressurem;
    }

    public void set_pressurem(Integer _pressurem) {
        this._pressurem = _pressurem;
    }

    public Integer get_rain() {
        return _rain;
    }

    public void set_rain(Integer _rain) {
        this._rain = _rain;
    }

    public Integer get_snow() {
        return _snow;
    }

    public void set_snow(Integer _snow) {
        this._snow = _snow;
    }

    public Integer get_tempm() {
        return _tempm;
    }

    public void set_tempm(Integer _tempm) {
        this._tempm = _tempm;
    }

    public Integer get_thunder() {
        return _thunder;
    }

    public void set_thunder(Integer _thunder) {
        this._thunder = _thunder;
    }

    public Integer get_tornado() {
        return _tornado;
    }

    public void set_tornado(Integer _tornado) {
        this._tornado = _tornado;
    }

    public Double get_vism() {
        return _vism;
    }

    public void set_vism(Double _vism) {
        this._vism = _vism;
    }

    public Integer get_wdird() {
        return _wdird;
    }

    public void set_wdird(Integer _wdird) {
        this._wdird = _wdird;
    }

    public String get_wdire() {
        return _wdire;
    }

    public void set_wdire(String _wdire) {
        this._wdire = _wdire;
    }

    public Double get_wgustm() {
        return _wgustm;
    }

    public void set_wgustm(Double _wgustm) {
        this._wgustm = _wgustm;
    }

    public Double get_windchillm() {
        return _windchillm;
    }

    public void set_windchillm(Double _windchillm) {
        this._windchillm = _windchillm;
    }

    public Double get_wspdm() {
        return _wspdm;
    }

    public void set_wspdm(Double _wspdm) {
        this._wspdm = _wspdm;
    }
}