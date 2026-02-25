package com.Weather.ServiceImplementation;

import com.Weather.Entity.Weather;
import com.Weather.Repository.WeatherRepository;
import com.Weather.Service.WeatherService;
import com.Weather.Util.CsvValueUtil;
import com.opencsv.CSVReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class WeatherServiceImpl implements WeatherService {

    @Autowired
    private WeatherRepository repository;
    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("yyyyMMdd-HH:mm");

    @Override
    public void uploadCSV(MultipartFile file) {
        try (CSVReader reader=new CSVReader(new InputStreamReader(file.getInputStream()))) {
            reader.readNext(); 
            String[] row;
            while ((row=reader.readNext())!=null) {
                Weather w = new Weather();
                w.setDatetime_utc(LocalDateTime.parse(row[0], FORMAT));
                w.set_conds(CsvValueUtil.toStringValue(row[1]));
                w.set_dewptm(CsvValueUtil.toInteger(row[2]));
                w.set_fog(CsvValueUtil.toInteger(row[3]));
                w.set_hail(CsvValueUtil.toInteger(row[4]));
                w.set_heatindexm(CsvValueUtil.toDouble(row[5]));
                w.set_hum(CsvValueUtil.toInteger(row[6]));
                w.set_precipm(CsvValueUtil.toDouble(row[7]));
                w.set_pressurem(CsvValueUtil.toInteger(row[8]));
                w.set_rain(CsvValueUtil.toInteger(row[9]));
                w.set_snow(CsvValueUtil.toInteger(row[10]));
                w.set_tempm(CsvValueUtil.toInteger(row[11]));
                w.set_thunder(CsvValueUtil.toInteger(row[12]));
                w.set_tornado(CsvValueUtil.toInteger(row[13]));
                w.set_vism(CsvValueUtil.toDouble(row[14]));
                w.set_wdird(CsvValueUtil.toInteger(row[15]));
                w.set_wdire(CsvValueUtil.toStringValue(row[16]));
                w.set_wgustm(CsvValueUtil.toDouble(row[17]));
                w.set_windchillm(CsvValueUtil.toDouble(row[18]));
                w.set_wspdm(CsvValueUtil.toDouble(row[19]));
                repository.save(w);
            }
        } catch(Exception e) {
            throw new RuntimeException("CSV processing failed", e);
        }
        
    }

    @Override
    public List<Weather> filterWeather(String start,String end,String sortBy,String direction) {
        Sort sort = direction.equalsIgnoreCase("desc")? Sort.by(sortBy).descending(): Sort.by(sortBy).ascending();
        return repository.findBetweenDates(LocalDateTime.parse(start, FORMAT),LocalDateTime.parse(end, FORMAT),sort);
    }
    
}