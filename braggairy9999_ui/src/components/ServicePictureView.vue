<template> 


    <div>
        <div class="row card-container">
            <div class="col service-card" v-for="service in services" :key="service.serviceId">
                <div class="service-info">
                
                         <div class="service-image">
                            <img :src="require('@/assets/a01.png')" alt="Service image" class="service-img" />
                        </div>

        		<div class="service-name"><a :href="'#service/' +  service.serviceId"  target="_blank" class="service-link">{{ service.name }}</a></div>
		  	        		<div class="service-detail">{{ service.price }}</div>
	  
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
        services: Array,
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

.service-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.service-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.service-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.service-info {
    margin-top: 0px;
}

.service-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.service-details p {
    margin-top: 0px;
    text-align: left;
}

.service-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.service-image {
	height: 200px;

}

.service-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
