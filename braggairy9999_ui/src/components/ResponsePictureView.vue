<template> 


    <div>
        <div class="row card-container">
            <div class="col response-card" v-for="response in responses" :key="response.responseId">
                <div class="response-info">
                
                         <div class="response-image">
                            <img :src="require('@/assets/a01.png')" alt="Response image" class="response-img" />
                        </div>

        		<div class="response-name"><a :href="'#response/' +  response.responseId"  target="_blank" class="response-link">{{ response.complaintId }}</a></div>
		  	        		<div class="response-detail">{{ response.responseText }}</div>
	        		<div class="response-detail">{{ response.date }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        responses: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.response-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.response-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.response-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.response-info {
    margin-top: 0px;
}

.response-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.response-details p {
    margin-top: 0px;
    text-align: left;
}

.response-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.response-image {
	height: 200px;

}

.response-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
