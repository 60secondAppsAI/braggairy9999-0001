<template> 


    <div>
        <div class="row card-container">
            <div class="col resolution-card" v-for="resolution in resolutions" :key="resolution.resolutionId">
                <div class="resolution-info">
                
                         <div class="resolution-image">
                            <img :src="require('@/assets/a01.png')" alt="Resolution image" class="resolution-img" />
                        </div>

        		<div class="resolution-name"><a :href="'#resolution/' +  resolution.resolutionId"  target="_blank" class="resolution-link">{{ resolution.issueId }}</a></div>
		  	        		<div class="resolution-detail">{{ resolution.resolvedDate }}</div>
	        		<div class="resolution-detail">{{ resolution.comments }}</div>
	  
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
        resolutions: Array,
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

.resolution-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.resolution-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.resolution-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.resolution-info {
    margin-top: 0px;
}

.resolution-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.resolution-details p {
    margin-top: 0px;
    text-align: left;
}

.resolution-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.resolution-image {
	height: 200px;

}

.resolution-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
