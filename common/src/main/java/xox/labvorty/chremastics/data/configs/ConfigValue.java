package xox.labvorty.chremastics.data.configs;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonArray;
import java.util.List;
import java.util.ArrayList;
import java.util.function.Supplier;
import java.util.function.Function;

public final class ConfigValue<T> {
    public final String key;
    private final T defaultValue;
    private final Function<JsonElement, T> decoder;
    private Supplier<? extends T> supplier;
    private ConfigValue(String key, T defaultValue, Function<JsonElement,T> decoder) {
        this.key = key; this.defaultValue = defaultValue; this.decoder = decoder;
        this.supplier = () -> defaultValue;
    }
    public T get() { return supplier.get(); }
    public void bind(Supplier<? extends T> supplier) { this.supplier = supplier; }
    public void load(JsonElement element) {
        T value = defaultValue;
        try { if (element != null) value = decoder.apply(element); } catch (RuntimeException ignored) {}
        T result = value; supplier = () -> result;
    }
    public static ConfigValue<Boolean> bool(String key, boolean value) { return new ConfigValue<>(key,value, e -> e.getAsBoolean()); }
    public static ConfigValue<Integer> number(String key, int value, int min, int max) { return new ConfigValue<>(key,value,e -> Math.clamp(e.getAsInt(),min,max)); }
    public static ConfigValue<Double> number(String key, double value, double min, double max) { return new ConfigValue<>(key,value,e -> { double d=e.getAsDouble(); return Double.isFinite(d) ? Math.clamp(d,min,max) : value; }); }
    public static ConfigValue<List<? extends String>> strings(String key) { return new ConfigValue<>(key,List.of(),e -> { List<String> result=new ArrayList<>(); for (JsonElement entry:e.getAsJsonArray()) if(entry.isJsonPrimitive() && entry.getAsJsonPrimitive().isString()) result.add(entry.getAsString()); return List.copyOf(result); }); }
}
