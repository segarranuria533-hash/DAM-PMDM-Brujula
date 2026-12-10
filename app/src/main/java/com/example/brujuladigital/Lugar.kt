import androidx.room.Entity
import androidx.room.PrimaryKey



@Entity(tableName=@"lugares")
data class Lugar(
    @PrimaryKey(autoGenerate=true )
    val id: Long= 0,
    val nombre: String,
    val descripcion: String,
    val latitud: Double,
    val longitud: Double,
    val fecha: Long= System.currentTimeMillis(),

)