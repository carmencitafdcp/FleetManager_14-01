package com.salesianostriana.dam.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.proxy.HibernateProxy;

import java.util.Objects;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class Conductor {
    @Id
    @GeneratedValue

    private Long id;
    private String nombre;
    private String email;

    @Builder.Default
    @OneToMany(mappedBy = "conductor", fetch = FetchType.LAZY)
    private java.util.List<Asignacion> asignaciones;


    public void añadirAsignacion(Asignacion asignacion) {
        if (asignacion != null && !asignaciones.contains(asignacion)) {
            asignaciones.add(asignacion);
            asignacion.setConductor(this);
        }
    }

    public void borrarAsignacion(Asignacion asignacion) {
        if (asignacion != null && asignaciones.remove(asignacion)) {
            asignacion.setConductor(null);
        }
    }

    @Override
    public final boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        Class<?> oEffectiveClass = o instanceof HibernateProxy ? ((HibernateProxy) o).getHibernateLazyInitializer().getPersistentClass() : o.getClass();
        Class<?> thisEffectiveClass = this instanceof HibernateProxy ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass() : this.getClass();
        if (thisEffectiveClass != oEffectiveClass) return false;
        Conductor conductor = (Conductor) o;
        return getId() != null && Objects.equals(getId(), conductor.getId());
    }

    @Override
    public final int hashCode() {
        return this instanceof HibernateProxy ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass().hashCode() : getClass().hashCode();
    }
}
