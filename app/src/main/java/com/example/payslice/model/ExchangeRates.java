package com.example.payslice.model;

import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Root;

import java.util.List;

@Root(name = "gesmes:Envelope", strict = false)
public class ExchangeRates {

    @Element(name = "Cube")
    private CubeWrapper cubeWrapper;

    public CubeWrapper getCubeWrapper() {
        return cubeWrapper;
    }

    public static class CubeWrapper {
        @Element(name = "Cube")
        private TimeCube timeCube;

        public TimeCube getTimeCube() {
            return timeCube;
        }
    }

    public static class TimeCube {
        @Attribute(name = "time", required = false)  // ✅ Aggiunto l'attributo time
        private String time;

        @ElementList(entry = "Cube", inline = true)
        private List<Rate> rates;

        public String getTime() {
            return time;
        }

        public List<Rate> getRates() {
            return rates;
        }

        public void setRates(List<Rate> rates) {
            this.rates = rates;
        }
    }
}
