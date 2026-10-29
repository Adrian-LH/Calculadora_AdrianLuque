
package com.example.tema3adnorid;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView resultado;

    private double primerNumero;
    private String operador = "";
    private boolean nuevaEntrada = true;
    private boolean hayOperacion = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_calculadora);

        resultado = findViewById(R.id.resultado);

        // Boton 0
        Button numeroCero = findViewById(R.id.numero0);
        numeroCero.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                escribirNumero("0");
            }
        });

        // Boton 1
        Button numero1 = findViewById(R.id.numero1);
        numero1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                escribirNumero("1");
            }
        });

        // Boton 2
        Button numero2 = findViewById(R.id.numero2);
        numero2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                escribirNumero("2");
            }
        });

        // Boton 3
        Button numero3 = findViewById(R.id.numero3);
        numero3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                escribirNumero("3");
            }
        });

        // Boton 4
        Button numero4 = findViewById(R.id.numero4);
        numero4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                escribirNumero("4");
            }
        });

        // Boton 5
        Button numero5 = findViewById(R.id.numero5);
        numero5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                escribirNumero("5");
            }
        });

        // Boton 6
        Button numero6 = findViewById(R.id.numero6);
        numero6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                escribirNumero("6");
            }
        });

        // Boton 7
        Button numero7 = findViewById(R.id.numero7);
        numero7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                escribirNumero("7");
            }
        });

        // Boton 8
        Button numero8 = findViewById(R.id.numero8);
        numero8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                escribirNumero("8");
            }
        });

        // Boton 9
        Button numero9 = findViewById(R.id.numero9);
        numero9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                escribirNumero("9");
            }
        });

        // Boton punto decimal
        Button btnPunto = findViewById(R.id.btnPunto);
        btnPunto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String texto = resultado.getText().toString();

                if (nuevaEntrada || texto.isEmpty()
                        || texto.equals("Error")) {
                    resultado.setText("0.");
                    nuevaEntrada = false;
                } else if (!texto.contains(".")) {
                    resultado.append(".");
                }
            }
        });

        // Boton suma
        Button btnMas = findViewById(R.id.btnMas);
        btnMas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                seleccionarOperador("+");
            }
        });

        // Boton resta
        Button btnMenos = findViewById(R.id.btnMenos);
        btnMenos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                seleccionarOperador("-");
            }
        });

        // Boton multiplicacion
        Button btnMulti = findViewById(R.id.btnMulti);
        btnMulti.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                seleccionarOperador("*");
            }
        });

        // Boton division
        Button btnDiv = findViewById(R.id.btnDiv);
        btnDiv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                seleccionarOperador("/");
            }
        });

        // Boton igual
        Button btnIgual = findViewById(R.id.btnIgual);
        btnIgual.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcular();
            }
        });

        // Boton  para borrarlo todo
        Button btnBorrarTodo = findViewById(R.id.btnBorrarTodo);
        btnBorrarTodo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resultado.setText("");
                primerNumero = 0;
                operador = "";
                hayOperacion = false;
                nuevaEntrada = true;
            }
        });

        // Borrar ultima cosa
        Button btnBorrar = findViewById(R.id.btnBorrar);
        btnBorrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String texto = resultado.getText().toString();

                if (!texto.isEmpty()) {
                    texto = texto.substring(0, texto.length() - 1);
                    resultado.setText(texto);
                }

                nuevaEntrada = texto.isEmpty();
            }
        });
    }

    // Escribe el numero pulsado y evita ceros iniciales
    private void escribirNumero(String numero) {
        String texto = resultado.getText().toString();

        if (nuevaEntrada || texto.equals("Error")) {
            resultado.setText(numero);
            nuevaEntrada = false;
        } else if (texto.equals("0")) {
            resultado.setText(numero);
        } else {
            resultado.append(numero);
        }
    }

    // Guarda el primer numero y la operacion q se va a hacer pero no la muestra
    private void seleccionarOperador(String op) {
        String texto = resultado.getText().toString();
    // Aqui hago q en caso de que no hya numero no se puede hacer una operacion
        if (texto.isEmpty() || texto.equals("Error")) {
            return;
        }

        primerNumero = Double.parseDouble(texto);
        operador = op;
        hayOperacion = true;
        nuevaEntrada = true;
    }

    // Metodo para realizar la operacion
    private void calcular() {
        String texto = resultado.getText().toString();

        if (!hayOperacion || texto.isEmpty()
                || texto.equals("Error") || operador.isEmpty()) {
            return;
        }

        double segundoNumero = Double.parseDouble(texto);
        double resultadoFinal;

        switch (operador) {
            case "+":
                resultadoFinal = primerNumero + segundoNumero;
                break;

            case "-":
                resultadoFinal = primerNumero - segundoNumero;
                break;

            case "*":
                resultadoFinal = primerNumero * segundoNumero;
                break;

            case "/":
                if (segundoNumero == 0) {
                    resultado.setText("Error");
                    limpiarOperacion();
                    nuevaEntrada = true;
                    return;
                }

                resultadoFinal = primerNumero / segundoNumero;
                break;

            default:
                return;
        }

        if (Double.isInfinite(resultadoFinal)
                || Double.isNaN(resultadoFinal)) {
            resultado.setText("Error");
        } else if (resultadoFinal == Math.floor(resultadoFinal)
                && Math.abs(resultadoFinal) < 1.0E16) {
            resultado.setText(String.valueOf((long) resultadoFinal));
        } else {
            resultado.setText(String.valueOf(resultadoFinal));
        }

        limpiarOperacion();
        nuevaEntrada = true;
    }

    // Metodo para limpiar
    private void limpiarOperacion() {
        operador = "";
        hayOperacion = false;
    }
}
