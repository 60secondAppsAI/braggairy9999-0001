<template> 


    <div>
        <div class="row card-container">
            <div class="col propertyService-card" v-for="propertyService in propertyServices" :key="propertyService.propertyServiceId">
                <div class="propertyService-info">
                
                         <div class="propertyService-image">
                            <img :src="require('@/assets/a01.png')" alt="PropertyService image" class="propertyService-img" />
                        </div>

        		<div class="propertyService-name"><a :href="'#propertyService/' +  propertyService.propertyServiceId"  target="_blank" class="propertyService-link">{{ propertyService.propertyId }}</a></div>
		  	        		<div class="propertyService-detail">{{ propertyService.serviceId }}</div>
	  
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
        propertyServices: Array,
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

.propertyService-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.propertyService-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.propertyService-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.propertyService-info {
    margin-top: 0px;
}

.propertyService-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.propertyService-details p {
    margin-top: 0px;
    text-align: left;
}

.propertyService-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.propertyService-image {
	height: 200px;

}

.propertyService-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
