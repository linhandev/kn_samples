package example

public class Box<T>(public val v: T)

public fun probe_raw_param(x: Box<String>): Unit {
}

public fun probe_foreign_param(x: Box<String>): Unit {
}
