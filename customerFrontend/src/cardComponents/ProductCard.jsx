import styles from './ProductCard.module.css';
const ProductCard = (props) =>{
    return (<> 
    <div id={styles.ProductCard}>
<div id={styles.ProductCardImg}> 
    <img src={props.ProductImg} alt={props.ProductImgAltText} />
</div>
<div id={styles.ProductInfo}>
<p id={styles.ProductName}>{props.ProductName}</p>
<p id={styles.ProductDiscription}>{props.ProductDiscription}</p>
<p id={styles.ProductPrice}>{props.ProductPrice}</p>
</div>
    </div>
    </>);
}

export default ProductCard;