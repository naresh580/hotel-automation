package com.hotel.service;

import com.hotel.model.Hotel;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ConsoleHotelPrinterTest {

    @Test
    void shouldPrintHotelState() {

        Hotel hotel = new Hotel(1, 1, 1);
        ConsoleHotelPrinter printer = new ConsoleHotelPrinter();

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        System.setOut(new PrintStream(outputStream));

        try {
            printer.print(hotel);
        } finally {
            System.setOut(originalOut);
        }

        String output = outputStream.toString();

        assertTrue(output.contains("Floor 1"));
        assertTrue(output.contains("Main corridor"));
        assertTrue(output.contains("Sub corridor"));
    }
}
