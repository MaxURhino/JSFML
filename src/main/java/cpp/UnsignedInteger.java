package cpp;

public final class UnsignedInteger extends Number implements Comparable<UnsignedInteger> {

    private final long value; // Store as long to handle unsigned range (0 to 4,294,967,295)
    private static final long MAX_VALUE = 0xFFFFFFFFL;
    private static final long MIN_VALUE = 0L;

    // ─── Constructors ──────────────────────────────────────────────────────────

    public UnsignedInteger(long value) {
        if (value < MIN_VALUE || value > MAX_VALUE) {
            throw new IllegalArgumentException(
                    "Value " + value + " is out of unsigned int range [0, 4294967295]"
            );
        }
        this.value = value;
    }

    public UnsignedInteger(int value) {
        this(Integer.toUnsignedLong(value));
    }

    public UnsignedInteger(String value) {
        this(Long.parseUnsignedLong(value));
    }

    // ─── Static factory methods ────────────────────────────────────────────────

    public static UnsignedInteger valueOf(long value)   { return new UnsignedInteger(value); }
    public static UnsignedInteger valueOf(int value)    { return new UnsignedInteger(value); }
    public static UnsignedInteger valueOf(String value) { return new UnsignedInteger(value); }

    // ─── Number abstract methods ───────────────────────────────────────────────

    @Override public int    intValue()    { return (int) value; }
    @Override public long   longValue()   { return value; }
    @Override public float  floatValue()  { return (float) value; }
    @Override public double doubleValue() { return (double) value; }

    // ─── Comparable ────────────────────────────────────────────────────────────

    @Override
    public int compareTo(UnsignedInteger other) {
        return Long.compareUnsigned(this.value, other.value);
    }

    // ─── Arithmetic ────────────────────────────────────────────────────────────

    public UnsignedInteger add(UnsignedInteger other) {
        return new UnsignedInteger(this.value + other.value);
    }

    public UnsignedInteger subtract(UnsignedInteger other) {
        return new UnsignedInteger(this.value - other.value);
    }

    public UnsignedInteger multiply(UnsignedInteger other) {
        return new UnsignedInteger(this.value * other.value);
    }

    public UnsignedInteger divide(UnsignedInteger other) {
        return new UnsignedInteger(this.value / other.value);
    }

    // ─── Object overrides ─────────────────────────────────────────────────────

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof UnsignedInteger)) return false;
        return this.value == ((UnsignedInteger) obj).value;
    }

    @Override public int    hashCode()  { return Long.hashCode(value); }
    @Override public String toString()  { return Long.toUnsignedString(value); }
}