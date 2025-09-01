import http from "../http-common"; 

class ResolutionService {
  getAllResolutions(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/resolution/resolutions`, searchDTO);
  }
 

  get(resolutionId) {
    return this.getRequest(`/resolution/${resolutionId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/resolution?field=${matchData}`, null);
  }

  addResolution(data) {
    return http.post("/resolution/addResolution", data);
  }

  update(data) {
  	return http.post("/resolution/updateResolution", data);
  }
  
  uploadImage(data,resolutionId) {
  	return http.postForm("/resolution/uploadImage/"+resolutionId, data);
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

export default new ResolutionService();
