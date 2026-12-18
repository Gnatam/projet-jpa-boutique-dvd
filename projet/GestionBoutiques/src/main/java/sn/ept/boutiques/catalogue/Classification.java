package sn.ept.boutiques.catalogue;

/** Classification MPAA. Stockée en VARCHAR (EnumType.STRING + @JdbcTypeCode) et non en ENUM MySQL. */
public enum Classification { G, PG, PG_13, R, NC_17 }
