async function registrar(){

    const nombre = document.getElementById("nombre").value;
    const dpi = document.getElementById("dpi").value;
    const biometria = document.getElementById("biometria").value;

    const data = {
        nombre,
        dpi,
        biometria
    };

    // VERIFICAR INTERNET
    if(!navigator.onLine){

        guardarOffline(data);

        document.getElementById("resultado").innerHTML = `
            <h3>Modo Offline</h3>

            <p>
                Transacción guardada localmente.
            </p>
        `;

        return;
    }

    enviarServidor(data);
}

async function enviarServidor(data){

    const response = await fetch(
        "http://localhost:8080/api/registro",
        {
            method:"POST",
            headers:{
                "Content-Type":"application/json"
            },
            body:JSON.stringify(data)
        }
    );

    const result = await response.json();

    document.getElementById("resultado").innerHTML = `
        <h3>Bloque generado</h3>

        <p><strong>Index:</strong> ${result.index}</p>

        <p><strong>Hash:</strong> ${result.hash}</p>
    `;

    // ACTUALIZAR ESTADÍSTICAS
    cargarEstadisticas();
}

function guardarOffline(data){

    let pendientes =
        JSON.parse(localStorage.getItem("pendientes"))
        || [];

    pendientes.push(data);

    localStorage.setItem(
        "pendientes",
        JSON.stringify(pendientes)
    );

    // ACTUALIZAR ESTADÍSTICAS
    cargarEstadisticas();
}

async function sincronizar(){

    if(!navigator.onLine){
        return;
    }

    let pendientes =
        JSON.parse(localStorage.getItem("pendientes"))
        || [];

    for(let data of pendientes){

        await enviarServidor(data);
    }

    localStorage.removeItem("pendientes");

    // ACTUALIZAR ESTADÍSTICAS
    cargarEstadisticas();

    console.log("Sincronización completada");
}

// Intentar sincronizar al cargar
sincronizar();

// Detectar regreso de internet
window.addEventListener(
    "online",
    sincronizar
);

async function cargarEstadisticas(){

    try{

        const response = await fetch(
            "http://localhost:8080/api/stats"
        );

        const stats = await response.json();

        document.getElementById(
            "usuariosCount"
        ).innerText = stats.ciudadanos;

        document.getElementById(
            "bloquesCount"
        ).innerText = stats.bloques;

        // OFFLINE

        let pendientes =
            JSON.parse(
                localStorage.getItem("pendientes")
            ) || [];

        document.getElementById(
            "offlineCount"
        ).innerText = pendientes.length;

    }catch(error){

        console.log(
            "Error cargando estadísticas"
        );
    }
}

// CARGAR STATS AL INICIO
cargarEstadisticas();