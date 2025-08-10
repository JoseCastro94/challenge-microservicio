package com.challenge.ms.dto;

import java.time.LocalDateTime;

public class GenericApiResponse<T> {
	private int codigoRespuesta;
	private String message;
	private T data;
	private String timestamp;

	public GenericApiResponse() {
		this.timestamp = LocalDateTime.now().toString();
	}
	
	public GenericApiResponse(String message, int codigoRespuesta) {
		this.message = message;
		this.data = null;
		this.codigoRespuesta = codigoRespuesta;
		this.timestamp = LocalDateTime.now().toString();
	}

	public GenericApiResponse(String message, T data, int codigoRespuesta) {
		this.message = message;
		this.data = data;
		this.codigoRespuesta = codigoRespuesta;
		this.timestamp = LocalDateTime.now().toString();
	}

	public int getCodigoRespuesta() {
		return codigoRespuesta;
	}

	public void setCodigoRespuesta(int codigoRespuesta) {
		this.codigoRespuesta = codigoRespuesta;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}

	public String getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(String timestamp) {
		this.timestamp = timestamp;
	}
}
