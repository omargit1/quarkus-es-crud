package com.example.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ElasticsearchResponse {
    @JsonProperty("_id")
    public String _id;
    @JsonProperty("_source")
    public Source _source;
    public Hits hits;

    public String get_id() {
        return _id;
    }

    public Source get_source() {
        return _source;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Hits {
        public List<Hit> hits;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Hit {
        @JsonProperty("_id")
        public String _id;
        @JsonProperty("_source")
        public Source _source;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Source {
        public String name;
        public String description;
        public double price;
        public String reference;
    }
}

