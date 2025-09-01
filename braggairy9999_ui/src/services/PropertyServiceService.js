import http from "../http-common"; 

class PropertyServiceService {
  getAllPropertyServices(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/propertyService/propertyServices`, searchDTO);
  }
 

  get(propertyServiceId) {
    return this.getRequest(`/propertyService/${propertyServiceId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/propertyService?field=${matchData}`, null);
  }

  addPropertyService(data) {
    return http.post("/propertyService/addPropertyService", data);
  }

  update(data) {
  	return http.post("/propertyService/updatePropertyService", data);
  }
  
  uploadImage(data,propertyServiceId) {
  	return http.postForm("/propertyService/uploadImage/"+propertyServiceId, data);
  }




	postRequest(url, data) {
		return http.post(url, data);
      };

	getRequest(url, params) {
        return http.get(url, {
        	params: params
        });
    };

}

export default new PropertyServiceService();
