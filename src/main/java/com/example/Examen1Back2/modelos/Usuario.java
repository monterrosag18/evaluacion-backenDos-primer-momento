package com.example.Examen1Back2.modelos;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

// Entidad Usuario
@Entity
@Table(name = "usuarios")
public class Usuario {

    // Identificador único del usuario
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Integer id;

    // Nombre del usuario
    @Column(nullable = false, length = 100)
    private String nombre;

    // Correo electrónico único
    @Column(name = "correo_electronico", unique = true)
    private String correoElectronico;
    // Contraseña del usuario
    private String contraseña;
    // Teléfono del usuario
    private String telefono;

    // Tipo de usuario (enum)
    @Enumerated(EnumType.STRING)
    private TipoUsuario tipoUsuario;

    // Relación uno a uno con Docente
    @OneToOne(mappedBy = "usuario")
    @JsonBackReference(value = "docente-usuario")
    private Docente docente;

    public Usuario() {
    }

    public Usuario(Integer id, String nombre, String correoElectronico, String contraseña, String telefono, TipoUsuario tipoUsuario) {
        this.id = id;
        this.nombre = nombre;
        this.correoElectronico = correoElectronico;
        this.contraseña = contraseña;
        this.telefono = telefono;
        this.tipoUsuario = tipoUsuario;
    }


}