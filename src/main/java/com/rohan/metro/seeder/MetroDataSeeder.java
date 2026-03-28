package com.rohan.metro.seeder;

import com.rohan.metro.entity.Connection;
import com.rohan.metro.entity.Station;
import com.rohan.metro.repository.ConnectionRepository;
import com.rohan.metro.repository.StationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class MetroDataSeeder implements CommandLineRunner {

    private final StationRepository stationRepo;
    private final ConnectionRepository connectionRepo;

    public MetroDataSeeder(StationRepository stationRepo, ConnectionRepository connectionRepo) {
        this.stationRepo = stationRepo;
        this.connectionRepo = connectionRepo;
    }

    @Override
    public void run(String... args) {
        if (connectionRepo.count() > 0) return;

        String[][] redLine = {
                {"Miyapur", "JNTU College", "2"},
                {"JNTU College", "KPHB Colony", "2"},
                {"KPHB Colony", "Kukatpally", "2"},
                {"Kukatpally", "Balanagar", "3"},
                {"Balanagar", "Moosapet", "2"},
                {"Moosapet", "Bharat Nagar", "2"},
                {"Bharat Nagar", "Erragadda", "2"},
                {"Erragadda", "ESI Hospital", "1"},
                {"ESI Hospital", "SR Nagar", "2"},
                {"SR Nagar", "Ameerpet", "2"},
                {"Ameerpet", "Punjagutta", "2"},
                {"Punjagutta", "Irrum Manzil", "2"},
                {"Irrum Manzil", "Khairatabad", "2"},
                {"Khairatabad", "Lakdikapul", "2"},
                {"Lakdikapul", "Assembly", "1"},
                {"Assembly", "Nampally", "1"},
                {"Nampally", "Gandhi Bhavan", "1"},
                {"Gandhi Bhavan", "Osmania Medical", "2"},
                {"Osmania Medical", "MG Bus Station", "1"},
                {"MG Bus Station", "Musarambagh", "2"},
                {"Musarambagh", "Dilsukhnagar", "2"},
                {"Dilsukhnagar", "Chaitanyapuri", "2"},
                {"Chaitanyapuri", "Victoria Memorial", "2"},
                {"Victoria Memorial", "LB Nagar", "2"}
        };

        String[][] blueLine = {
                {"Nagole", "Uppal", "3"},
                {"Uppal", "Stadium", "2"},
                {"Stadium", "NGRI", "2"},
                {"NGRI", "Habsiguda", "2"},
                {"Habsiguda", "Tarnaka", "2"},
                {"Tarnaka", "Mettuguda", "2"},
                {"Mettuguda", "Parade Grounds", "2"},
                {"Parade Grounds", "Secunderabad West", "2"},
                {"Secunderabad West", "Gandhi Hospital", "2"},
                {"Gandhi Hospital", "Musheerabad", "2"},
                {"Musheerabad", "RTC Cross Roads", "2"},
                {"RTC Cross Roads", "Chikkadpally", "2"},
                {"Chikkadpally", "Narayanguda", "2"},
                {"Narayanguda", "Sultan Bazar", "2"},
                {"Sultan Bazar", "MG Bus Station", "2"},
                {"MG Bus Station", "Ameerpet", "3"},
                {"Ameerpet", "Madhura Nagar", "2"},
                {"Madhura Nagar", "Yusufguda", "2"},
                {"Yusufguda", "Road No 5 Jubilee Hills", "2"},
                {"Road No 5 Jubilee Hills", "Prakash Nagar", "2"},
                {"Prakash Nagar", "Begumpet", "2"},
                {"Begumpet", "HITEC City", "4"},
                {"HITEC City", "Raidurg", "2"}
        };

        String[][] greenLine = {
                {"JBS Parade Ground", "Secunderabad East", "2"},
                {"Secunderabad East", "Mettuguda", "2"},
                {"Mettuguda", "Tarnaka", "2"},
                {"Tarnaka", "Habsiguda", "2"},
                {"Habsiguda", "NGRI", "2"},
                {"NGRI", "Stadium", "2"},
                {"Stadium", "Uppal", "2"},
                {"Uppal", "MG Bus Station", "5"}
        };

        saveConnections(redLine, "RED");
        saveConnections(blueLine, "BLUE");
        saveConnections(greenLine, "GREEN");

        connectionRepo.findAll().forEach(c -> {
            if (stationRepo.findByName(c.getFromStation()) == null)
                stationRepo.save(new Station(c.getFromStation()));
            if (stationRepo.findByName(c.getToStation()) == null)
                stationRepo.save(new Station(c.getToStation()));
        });
    }

    private void saveConnections(String[][] line, String lineName) {
        for (String[] c : line) {
            connectionRepo.save(new Connection(c[0], c[1], Integer.parseInt(c[2]), lineName));
            connectionRepo.save(new Connection(c[1], c[0], Integer.parseInt(c[2]), lineName));
        }
    }
}